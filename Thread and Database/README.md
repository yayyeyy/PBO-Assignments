# MyFlix Watchlist Manager · Thread and Database (JDBC DAO)

![Java](https://img.shields.io/badge/Java-Swing%20GUI-orange?logo=openjdk)
![Database](https://img.shields.io/badge/Database-MySQL%20%2F%20MariaDB-blue?logo=mysql)
![Pattern](https://img.shields.io/badge/Architecture-DAO%20%2B%20Transactions-success)

A desktop CRUD application built for the **Object-Oriented Programming (PBO)** course. It demonstrates how to keep a **Java Swing GUI** responsive by running **JDBC (MySQL/MariaDB)** database operations on background threads using the **DAO Pattern** and **Transaction Management**.

---

## Key Features

| Feature | Implementation |
| :--- | :--- |
| **Database Connectivity** | MySQL/MariaDB via `mysql-connector-j-26.10.0.jar` |
| **DAO Pattern** | Clean separation across `model`, `dao`, and `gui` packages |
| **CRUD Operations** | Create, Read, Update, and Delete records in the `watchlist` table |
| **Security** | Uses `PreparedStatement` to prevent SQL Injection and `ResultSet` for mapping |
| **Transactions** | Explicit `setAutoCommit(false)`, `commit()`, and `rollback()` on write queries |
| **Multithreading** | Background `Thread` (`DB-Load-*`, `DB-Save-*`, `DB-Update-*`, `DB-Delete-*`) + `SwingUtilities.invokeLater` |
| **Responsive UI** | Disables buttons and displays real-time status (`Saving...`, `Updating...`, `Deleting...`, `Loading...`) |

---

## Project Structure

```text
Thread and Database/
├── lib/
│   └── mysql-connector-j-26.10.0.jar
├── src/
│   ├── model/
│   │   └── WatchlistItem.java
│   ├── dao/
│   │   ├── DBUtil.java
│   │   └── WatchlistDAO.java
│   └── gui/
│       └── MyFlixGUI.java
├── screenshoot/
│   ├── saving.png
│   └── result.png
└── README.md
```

---

## How It Works (Threading Flow)

```text
User clicks button (Add / Update / Delete / Refresh)
   │
   ▼
[UI Thread / EDT] Disables buttons & updates status label ("Saving...")
   │
   ▼
[Background Thread] Executes JDBC DAO query with transaction (+ optional 1.2s delay)
   │
   ▼
[SwingUtilities.invokeLater] Refreshes JTable, re-enables buttons & updates status
```

---

## Database Setup

Run the following SQL script in MySQL / MariaDB (e.g., via XAMPP Shell or phpMyAdmin):

```sql
USE MyFlix;

CREATE TABLE IF NOT EXISTS watchlist (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    genre VARCHAR(50) NOT NULL,
    status VARCHAR(20) NOT NULL
);

INSERT INTO watchlist (title, genre, status) VALUES
('Inception', 'Sci-Fi', 'Watched'),
('Interstellar', 'Sci-Fi', 'Watching'),
('Parasite', 'Thriller', 'Plan to Watch');
```

---

## How to Compile & Run

1. Make sure **MySQL** is running in XAMPP.
2. Open a terminal inside the `Thread and Database/` folder and run:

```powershell
javac -cp "lib\mysql-connector-j-26.10.0.jar" -d "out" src\model\*.java src\dao\*.java src\gui\*.java
java -cp "out;lib\mysql-connector-j-26.10.0.jar" gui.MyFlixGUI
```

*(Tip: Keep the **Simulate DB delay (1.2s)** checkbox enabled to easily observe the background thread and disabled button state.)*

---

## Screenshots

### 1. Saving State (`DB-Save` thread running, buttons disabled)
![Saving State](screenshoot/saving.png)

### 2. CRUD Result (Data loaded into `JTable`)
![CRUD Result](screenshoot/result.png)
