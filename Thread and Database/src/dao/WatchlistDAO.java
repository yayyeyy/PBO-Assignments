package dao;

import model.WatchlistItem;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WatchlistDAO {

    // READ
    public List<WatchlistItem> getAll() throws SQLException {
        List<WatchlistItem> list = new ArrayList<>();
        String sql = "SELECT id, title, genre, status FROM watchlist ORDER BY id";

        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new WatchlistItem(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getString("status")
                ));
            }
        }
        return list;
    }

    // CREATE with Transaction
    public int insert(WatchlistItem item) throws SQLException {
        String sql = "INSERT INTO watchlist(title, genre, status) VALUES (?, ?, ?)";
        try (Connection c = DBUtil.getConnection()) {
            c.setAutoCommit(false); // mulai transaction
            try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, item.getTitle());
                ps.setString(2, item.getGenre());
                ps.setString(3, item.getStatus());
                ps.executeUpdate();

                int generatedId = -1;
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        generatedId = keys.getInt(1);
                    }
                }
                c.commit(); // commit transaction
                return generatedId;
            } catch (SQLException e) {
                c.rollback(); // rollback jika gagal
                throw e;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }

    // UPDATE with Transaction
    public int update(WatchlistItem item) throws SQLException {
        String sql = "UPDATE watchlist SET title = ?, genre = ?, status = ? WHERE id = ?";
        try (Connection c = DBUtil.getConnection()) {
            c.setAutoCommit(false);
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, item.getTitle());
                ps.setString(2, item.getGenre());
                ps.setString(3, item.getStatus());
                ps.setInt(4, item.getId());
                int rows = ps.executeUpdate();
                c.commit();
                return rows;
            } catch (SQLException e) {
                c.rollback();
                throw e;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }

    // DELETE with Transaction
    public int delete(int id) throws SQLException {
        String sql = "DELETE FROM watchlist WHERE id = ?";
        try (Connection c = DBUtil.getConnection()) {
            c.setAutoCommit(false);
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                c.commit();
                return rows;
            } catch (SQLException e) {
                c.rollback();
                throw e;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }
}
