# Object-Oriented Programming (PBO) Assignments

![Java](https://img.shields.io/badge/Java-Core%20%26%20Swing-orange?logo=openjdk)
![Database](https://img.shields.io/badge/Database-MySQL%20%2F%20MariaDB-blue?logo=mysql)
![Course](https://img.shields.io/badge/University%20of%20Mataram-Semester%203-success)

A curated collection of Java projects built by **Yara Dzakiyatul Fitriyah** (`yayyeyy`) for the **Object-Oriented Programming (PBO)** course. This repository tracks my progression from core OOP fundamentals and desktop GUI design to multithreaded database applications using JDBC.

---

## Assignments Overview

| # | Project / Folder | Topic | Key Concepts |
| :-: | :--- | :--- | :--- |
| **1** | [Array and Arraylist](./Array%20and%20Arraylist) | Bank Account Simulation | `Array`, `ArrayList`, Encapsulation, Static Members |
| **2** | [Inheritance and Polymorphism](./Inheritance%20and%20Polymorphism) | Geometry Hierarchy | Multilevel Inheritance, `super`, Overriding, Polymorphism |
| **3** | [GUI](./GUI) | Song Selector App | Java Swing, `BorderLayout`, `GridLayout`, `ActionListener` |
| **4** | [Thread and Database](./Thread%20and%20Database) | MyFlix Watchlist Manager | Java Threads, JDBC (MySQL), DAO Pattern, Transactions |

---

## What's Inside

### 1. [Array and ArrayList](./Array%20and%20Arraylist)
A console-based banking simulation managing multiple accounts and tracking total transactions across instances.
- Uses fixed-size **Arrays** for initial balances and dynamic **ArrayLists** to store `Bank` objects.
- Applies **encapsulation** (`private`) and **static variables** to maintain shared transaction counts.

### 2. [Inheritance and Polymorphism](./Inheritance%20and%20Polymorphism)
A geometry class hierarchy (`Shape`, `Square`, `Circle`, and `Cylinder`) modeling real-world parent-child relationships.
- Demonstrates **single and multilevel inheritance** (`extends`) alongside constructor chaining (`super`).
- Implements **method overriding** and **runtime polymorphism** to compute and display shape area or volume dynamically.

### 3. [GUI Assignment](./GUI)
An interactive desktop application (**Song Selector App**) built with **Java Swing** that lets users pick an artist, enter a song title, and display the result with basic input validation.
- Structured with top-level (`JFrame`) and intermediate (`JPanel`) containers arranged via `BorderLayout` and `GridLayout`.
- Powered by atomic Swing components and event handling through `ActionListener`.

### 4. [Thread and Database · MyFlix Watchlist Manager](./Thread%20and%20Database)
A full CRUD desktop application that keeps the **Java Swing GUI** responsive by executing **MySQL/MariaDB** database queries on background threads.
- Separates concerns with the **DAO Pattern** (`model`, `dao`, `gui`) and secures queries using `PreparedStatement`.
- Implements explicit **transaction management** (`commit` / `rollback`) and safe UI updates via `SwingUtilities.invokeLater`.

---

## Repository Structure

```text
PBO-Assignments/
├── Array and Arraylist/
├── Inheritance and Polymorphism/
├── GUI/
├── Thread and Database/
└── README.md
```

---

## Getting Started

To explore or run any project, navigate into its respective folder and follow the instructions inside its own `README.md`.

```powershell
git clone [https://github.com/yayyeyy/PBO-Assignments.git](https://github.com/yayyeyy/PBO-Assignments.git)
cd PBO-Assignments
```
