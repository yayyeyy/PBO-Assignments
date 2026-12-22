# Task 6 · MyFlix Watchlist Manager (Thread + JDBC DAO)

A case study demonstrating the integration of **Java Threads**, **JDBC (MySQL)**, the **DAO Pattern with Transactions**, and a **Java Swing GUI** using the `MyFlix` database (`watchlist` table).

## Project Structure
```text
task6/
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
├── screenshot/
│   ├── saving.png
│   └── result.png
└── README.md
Key Concepts & Features
Database Connection: Connects to MySQL/MariaDB using mysql-connector-j-26.10.0.jar, added under Referenced Libraries in VS Code.
DAO Pattern: Separates data modeling (model/WatchlistItem), database access (dao/DBUtil and dao/WatchlistDAO), and UI logic (gui/MyFlixGUI).
CRUD Operations: Supports Create, Read, Update, and Delete on the watchlist table.
PreparedStatement & ResultSet: Uses PreparedStatement to prevent SQL injection and safely maps query results from ResultSet.
Transaction Management: Uses setAutoCommit(false), commit(), and rollback() for INSERT, UPDATE, and DELETE operations.
Thread + Swing EDT Pattern: Executes database operations on background threads (DB-Load-*, DB-Save-*, DB-Update-*, DB-Delete-*), then updates the UI safely on the Event Dispatch Thread via SwingUtilities.invokeLater.
Responsive UI State: Disables action buttons and displays status labels ("Saving...", "Updating...", "Deleting...", "Loading...") while tasks are running. Includes a Simulate DB delay (1.2s) checkbox to make status transitions easy to observe.
Database Setup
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
How to Compile & Run

Make sure the MySQL service is running, then run the following commands from the project folder:

javac -cp "lib\mysql-connector-j-26.10.0.jar" -d "out" src\model\*.java src\dao\*.java src\gui\*.java
java -cp "out;lib\mysql-connector-j-26.10.0.jar" gui.MyFlixGUI
## Screenshots
### Saving Data (`Saving...` state)
![Saving State](screenshot/saving.png)

### CRUD Result
![CRUD Result](screenshot/result.png)