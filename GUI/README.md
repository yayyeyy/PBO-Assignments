# Song Selector App · Java Swing GUI

![Java](https://img.shields.io/badge/Java-Swing%20GUI-orange?logo=openjdk)
![Layout](https://img.shields.io/badge/Layout-BorderLayout%20%2B%20GridLayout-blue)
![Event](https://img.shields.io/badge/Event-ActionListener-success)

A simple desktop application built for the **Object-Oriented Programming (PBO)** course. It demonstrates the core building blocks of **Java Swing**, including top-level and intermediate containers, layout managers, atomic UI components, and event handling with `ActionListener`.

---

## Key Concepts

| Concept | Implementation |
| :--- | :--- |
| **Top-Level Container** | `JFrame` (`Aplikasi Pilih Lagu`) as the main application window |
| **Intermediate Container** | `JPanel` to group form inputs, button, and output label |
| **Layout Managers** | `BorderLayout` on the frame (`NORTH` & `CENTER`) and `GridLayout(3, 2, 10, 10)` on the panel |
| **Atomic Components** | `JLabel`, `JComboBox<String>` (artist dropdown), `JTextField` (song title input), and `JButton` |
| **Event Handling** | `ActionListener` on the `Pilih Lagu` button to read input, validate empty text, and update the result label |

---

## Project Structure

```text
GUI/
├── AplikasiPilihLagu.java
├── result.png
└── README.md
```

---

## How to Compile & Run

Open a terminal inside the `GUI/` folder and run:

```powershell
javac AplikasiPilihLagu.java
java AplikasiPilihLagu
```

---

## How It Works

1. Choose an artist from the dropdown (`Taylor Swift`, `Bruno Mars`, `Ariana Grande`, `The Weeknd`, or `NIKI`).
2. Enter a song title in the **Judul Lagu** field.
3. Click **Pilih Lagu**:
   - If the song title field is empty, it displays: `Masukkan judul lagu dulu!`
   - Otherwise, it displays: `Pilihan: <Artist> - <Song Title>`

---

## Screenshot

<img width="366" height="161" alt="result" src="https://github.com/user-attachments/assets/e7cdeb9e-a512-44f1-b924-80bd02deb4ff" />

