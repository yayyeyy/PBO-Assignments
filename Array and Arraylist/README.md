# Bank Account Simulation · Array and ArrayList

![Java](https://img.shields.io/badge/Java-Core%20OOP-orange?logo=openjdk)
![Topic](https://img.shields.io/badge/Topic-Array%20%26%20ArrayList-blue)
![Concept](https://img.shields.io/badge/Concept-Encapsulation%20%26%20Static-success)

A simple console-based banking simulation built for the **Object-Oriented Programming (PBO)** course. It demonstrates how **Arrays**, **ArrayLists**, **Encapsulation**, and **Static Members** work together in Java to manage multiple bank accounts and track total transactions.

---

## Key Concepts

| Concept | Implementation |
| :--- | :--- |
| **Array** | `int[] saldoAwal` stores fixed-size initial balances for creating accounts |
| **ArrayList** | `ArrayList<Bank> daftarBank` dynamically stores multiple `Bank` objects |
| **Encapsulation** | `private int balance` accessed via `getBalance()`, `deposit()`, and `withdraw()` |
| **Constructor** | `public Bank(int balance)` initializes each account's starting balance |
| **Static Variable** | `static int transaksi` tracks total deposit and withdrawal operations across all accounts |

---

## Project Structure

```text
Array and Arraylist/
├── Bank.java
├── BankDemo.java
└── README.md
```

---

## How to Compile & Run

Open a terminal inside the `Array and Arraylist/` folder and run:

```powershell
javac Bank.java BankDemo.java
java BankDemo
```

---

## Expected Output

```text
Welcome to Bank ABC
Saldo rekening 1 : Rp 100000
Saldo rekening 2 : Rp 200000
Saldo rekening 3 : Rp 300000

After deposit Rp 50000
Saldo rekening 1 : Rp 150000

After withdraw Rp 25000
Saldo rekening 2 : Rp 175000

Total transaksi : 2
```
