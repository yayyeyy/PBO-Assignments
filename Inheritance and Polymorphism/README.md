# Geometry Hierarchy · Inheritance & Polymorphism

![Java](https://img.shields.io/badge/Java-Core%20OOP-orange?logo=openjdk)
![Topic](https://img.shields.io/badge/Topic-Inheritance%20%26%20Polymorphism-blue)
![Concept](https://img.shields.io/badge/Concept-Method%20Overriding%20%26%20super-success)

A console-based Java program built for the **Object-Oriented Programming (PBO)** course. It demonstrates **single & multilevel inheritance**, **constructor chaining (`super`)**, **method overriding**, and **runtime polymorphism** using a hierarchy of geometric shapes (`Shape`, `Square`, `Circle`, and `Cylinder`).

---

## Key Concepts

| Concept | Implementation |
| :--- | :--- |
| **Inheritance (`extends`)** | `Square` and `Circle` extend `Shape`; `Cylinder` extends `Circle` (multilevel inheritance) |
| **Access Modifier (`protected`)** | `color`, `radius`, and `PI` are declared `protected` so subclasses can access them directly |
| **Constructor Chaining (`super`)** | Subclasses invoke parent constructors via `super(color)` and `super(radius, color)` |
| **Method Overriding (`@Override`)** | Each subclass overrides `printInfo()` to display its own calculated area or volume |
| **Runtime Polymorphism** | `Circle cylinder = new Cylinder(10, 7, "yellow");` calls `Cylinder.printInfo()` at runtime |
| **Code Reuse** | `Cylinder.volume()` reuses `Circle.area()` to calculate volume (`area() * height`) |

---

## Class Hierarchy

```text
Shape (color)
 ├── Square (side)
 └── Circle (radius, PI)
      └── Cylinder (height)
```

---

## Project Structure

```text
Inheritance and Polymorphism/
├── Shape.java
├── Square.java
├── Circle.java
├── Cylinder.java
├── Driver.java
└── README.md
```

---

## How to Compile & Run

Open a terminal inside the `Inheritance and Polymorphism/` folder and run:

```powershell
javac *.java
java Driver
```

---

## Expected Output

```text
Square colored blue, area = 25.0
Circle green, area = 154.0
Cylinder yellow, volume = 1540.0
```
