package gui;

import dao.WatchlistDAO;
import model.WatchlistItem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class MyFlixGUI extends JFrame {
    private final JTextField tfTitle = new JTextField(14);
    private final JTextField tfGenre = new JTextField(10);
    private final JComboBox<String> cbStatus = new JComboBox<>(
            new String[]{"Plan to Watch", "Watching", "Watched"}
    );
    private final JCheckBox chkDelay = new JCheckBox("Simulate DB delay (1.2s)", true);

    private final JButton btnAdd = new JButton("Add");
    private final JButton btnUpdate = new JButton("Update");
    private final JButton btnDelete = new JButton("Delete");
    private final JButton btnRefresh = new JButton("Refresh");
    private final JLabel lblStatus = new JLabel("Status: Idle");

    private final DefaultTableModel model =
            new DefaultTableModel(new String[]{"ID", "Title", "Genre", "Status"}, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
    private final JTable table = new JTable(model);

    private final WatchlistDAO dao = new WatchlistDAO();
    private final AtomicInteger threadCounter = new AtomicInteger(1);

    public MyFlixGUI() {
        super("MyFlix Watchlist Manager - Thread + JDBC DAO");

        // Top Panel (Form Input)
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        formPanel.add(new JLabel("Title:"));
        formPanel.add(tfTitle);
        formPanel.add(new JLabel("Genre:"));
        formPanel.add(tfGenre);
        formPanel.add(new JLabel("Status:"));
        formPanel.add(cbStatus);
        formPanel.add(chkDelay);

        // Button Panel
        JPanel buttonBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        buttonBar.add(btnAdd);
        buttonBar.add(btnUpdate);
        buttonBar.add(btnDelete);
        buttonBar.add(btnRefresh);

        JPanel topContainer = new JPanel(new BorderLayout());
        topContainer.add(formPanel, BorderLayout.NORTH);
        topContainer.add(buttonBar, BorderLayout.SOUTH);

        // Bottom Status Bar
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
        statusPanel.add(lblStatus, BorderLayout.WEST);

        // Main Layout
        add(topContainer, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(statusPanel, BorderLayout.SOUTH);

        // Auto-fill form when row clicked
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (!e.getValueIsAdjusting() && row != -1) {
                tfTitle.setText(model.getValueAt(row, 1).toString());
                tfGenre.setText(model.getValueAt(row, 2).toString());
                cbStatus.setSelectedItem(model.getValueAt(row, 3).toString());
            }
        });

        // Action Listeners
        btnAdd.addActionListener(e -> addItem());
        btnUpdate.addActionListener(e -> updateItem());
        btnDelete.addActionListener(e -> deleteItem());
        btnRefresh.addActionListener(e -> loadItems());

        setSize(760, 440);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        loadItems();
    }

    private void setBusy(boolean busy, String statusText) {
        btnAdd.setEnabled(!busy);
        btnUpdate.setEnabled(!busy);
        btnDelete.setEnabled(!busy);
        btnRefresh.setEnabled(!busy);
        lblStatus.setText("Status: " + statusText);
    }

    private void simulateDelayIfChecked() {
        if (chkDelay.isSelected()) {
            try {
                Thread.sleep(1200);
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private void loadItems() {
        String threadName = "DB-Load-" + threadCounter.getAndIncrement();
        setBusy(true, "Loading... (" + threadName + ")");

        new Thread(() -> {
            try {
                simulateDelayIfChecked();
                List<WatchlistItem> list = dao.getAll();
                SwingUtilities.invokeLater(() -> {
                    model.setRowCount(0);
                    for (WatchlistItem item : list) {
                        model.addRow(new Object[]{
                                item.getId(),
                                item.getTitle(),
                                item.getGenre(),
                                item.getStatus()
                        });
                    }
                    setBusy(false, "Loaded " + list.size() + " rows via " + threadName);
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    setBusy(false, "Error loading data");
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                });
            }
        }, threadName).start();
    }

    private void addItem() {
        String title = tfTitle.getText().trim();
        String genre = tfGenre.getText().trim();
        String status = (String) cbStatus.getSelectedItem();

        if (title.isEmpty() || genre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title dan Genre tidak boleh kosong!");
            return;
        }

        String threadName = "DB-Save-" + threadCounter.getAndIncrement();
        setBusy(true, "Saving... (" + threadName + ")");

        new Thread(() -> {
            try {
                simulateDelayIfChecked();
                dao.insert(new WatchlistItem(0, title, genre, status));
                SwingUtilities.invokeLater(() -> {
                    tfTitle.setText("");
                    tfGenre.setText("");
                    setBusy(false, "Saved via " + threadName + "!");
                    loadItems();
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    setBusy(false, "Save failed");
                    JOptionPane.showMessageDialog(this, "Error adding data: " + ex.getMessage());
                });
            }
        }, threadName).start();
    }

    private void updateItem() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris di tabel yang mau di-update!");
            return;
        }

        int id = (int) model.getValueAt(row, 0);
        String title = tfTitle.getText().trim();
        String genre = tfGenre.getText().trim();
        String status = (String) cbStatus.getSelectedItem();

        if (title.isEmpty() || genre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title dan Genre tidak boleh kosong!");
            return;
        }

        String threadName = "DB-Update-" + threadCounter.getAndIncrement();
        setBusy(true, "Updating... (" + threadName + ")");

        new Thread(() -> {
            try {
                simulateDelayIfChecked();
                dao.update(new WatchlistItem(id, title, genre, status));
                SwingUtilities.invokeLater(() -> {
                    setBusy(false, "Updated via " + threadName + "!");
                    loadItems();
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    setBusy(false, "Update failed");
                    JOptionPane.showMessageDialog(this, "Error updating data: " + ex.getMessage());
                });
            }
        }, threadName).start();
    }

    private void deleteItem() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris di tabel yang mau dihapus!");
            return;
        }

        int id = (int) model.getValueAt(row, 0);
        String threadName = "DB-Delete-" + threadCounter.getAndIncrement();
        setBusy(true, "Deleting... (" + threadName + ")");

        new Thread(() -> {
            try {
                simulateDelayIfChecked();
                dao.delete(id);
                SwingUtilities.invokeLater(() -> {
                    tfTitle.setText("");
                    tfGenre.setText("");
                    setBusy(false, "Deleted via " + threadName + "!");
                    loadItems();
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    setBusy(false, "Delete failed");
                    JOptionPane.showMessageDialog(this, "Error deleting data: " + ex.getMessage());
                });
            }
        }, threadName).start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MyFlixGUI().setVisible(true));
    }
}
