# Java OOP Project — Shape Hierarchy

A complete Java project demonstrating all core Object-Oriented Programming concepts through a Shape class hierarchy.

---

## OOP Concepts Covered

| Concept | Where It Appears |
|---|---|
| **Inheritance** | `Circle`, `Rectangle`, `Triangle` all extend abstract `Shape` |
| **Polymorphism** | `Shape[]` array holds all types; `area()`, `perimeter()`, `toString()` resolved at runtime |
| **Abstract Class** | `Shape` is abstract — cannot be instantiated directly |
| **Interfaces** | `Drawable` and `Resizable` — implemented by all shape classes |
| **Encapsulation** | All fields are `private`; accessed via `getters` and `setters` |
| **Method Overriding** | `area()`, `perimeter()`, `toString()`, `draw()`, `resize()` overridden in each subclass |
| **Method Overloading** | `describe()` has 3 versions with different parameters; `findLargest()` has 2 versions |

---

## Project Structure

```
ShapeProject/
├── Shape.java           # Abstract base class (Encapsulation, Overloading)
├── Drawable.java        # Interface with draw() and default drawWithBorder()
├── Resizable.java       # Interface with resize() and default sizeCategory()
├── Circle.java          # Extends Shape, implements Drawable + Resizable
├── Rectangle.java       # Extends Shape, implements Drawable + Resizable
├── Triangle.java        # Extends Shape, implements Drawable + Resizable
├── ShapeUtils.java      # Utility class — polymorphic static methods
├── Main.java            # Entry point — demonstrates all concepts
└── README.md
```

---

## Class Diagram

```
          +------------------+
          |   <<abstract>>   |
          |      Shape       |
          |------------------|
          | -name: String    |
          | -color: String   |
          |------------------|
          | +area(): double  |  ← abstract
          | +perimeter()     |  ← abstract
          | +displayInfo()   |
          | +describe()      |  ← overloaded (3 versions)
          | +toString()      |  ← overridden
          +--------+---------+
                   |
       +-----------+-----------+
       |           |           |
  +----+----+ +----+----+ +----+-----+
  | Circle  | |Rectangle| | Triangle |
  +---------+ +---------+ +----------+
  +-Drawable+ +-Drawable+ +-Drawable-+
  +-Resizabl+ +-Resizabl+ +-Resizabl-+

         +-------------+    +-------------+
         | <<interface>>|    | <<interface>>|
         |  Drawable    |    |  Resizable   |
         |-------------|    |--------------|
         | +draw()      |    | +resize()    |
         | +drawWithBo..|    | +sizeCateg..|
         +-------------+    +-------------+
```

---

## How to Compile and Run

### Prerequisites
- Java JDK 8 or above installed
- Check: `java -version` and `javac -version`
- Install on Ubuntu: `sudo apt install default-jdk`
- Install on Fedora: `sudo dnf install java-17-openjdk-devel`

### Step 1 — Navigate to the project folder
```bash
cd ShapeProject
```

### Step 2 — Compile all Java files
```bash
javac *.java
```
This compiles all `.java` files and generates `.class` bytecode files.

### Step 3 — Run the program
```bash
java Main
```

### Expected Output (excerpt)
```
==================================================
   JAVA OOP PROJECT — SHAPE HIERARCHY
==================================================

--- 1. Creating Shape Objects ---
--- 2. Polymorphism: displayInfo() on each shape ---
--------------------------------------------------
  Shape     : Circle
  Color     : Red
  Area      : 153.94
  Perimeter : 43.98
--------------------------------------------------
  Shape     : Rectangle
  Color     : Blue
  Area      : 50.00
  Perimeter : 30.00
--------------------------------------------------
  Shape     : Triangle
  Color     : Green
  Area      : 24.00
  Perimeter : 24.00

--- 4. Method Overloading: describe() ---
  I am a Red Circle.
  I am a Red Circle.
    Area=153.94, Perimeter=43.98
  I am a Red Circle. Note: Favourite shape!

--- 5. Interfaces: Drawable ---
  Drawing a Red Circle with radius=7.0
      ***
   *     *
  *       *
   *     *
      ***

--- 8. Shapes sorted by area (ascending) ---
  Triangle [color=Pink, area=6.00, perimeter=12.00], sides=[3.0,4.0,5.0], type=Scalene
  Rectangle [color=Yellow, area=24.00, perimeter=20.00], width=4.0, height=6.0
  Circle [color=Orange, area=78.54, perimeter=31.42], radius=5.0
```

---

## Key Concepts Explained

### Inheritance
`Circle`, `Rectangle`, and `Triangle` all extend `Shape`. They inherit `name`, `color`, `displayInfo()`, `describe()`, and `toString()` without rewriting them.

### Polymorphism
The `Shape[]` array in `Main.java` holds objects of different types. When `s.area()` is called in a loop, Java decides at **runtime** which class's `area()` to invoke — this is **runtime polymorphism**.

### Abstract Class
`Shape` is declared `abstract` because you cannot have a generic "shape" without knowing its dimensions. You can never write `new Shape(...)` directly.

### Interfaces
`Drawable` and `Resizable` define behaviour contracts. A class can implement **multiple interfaces** (Java does not allow multiple class inheritance), which is why all three shapes implement both.

### Encapsulation
Every field (`radius`, `width`, `height`, `color`, `name`) is `private`. External code must use `getColor()`, `setRadius()` etc. — this protects the object's internal state.

### Method Overriding
Each subclass provides its own version of `area()`, `perimeter()`, `draw()`, `resize()`, and `toString()`. The `@Override` annotation confirms intentional overriding.

### Method Overloading
`describe()` in `Shape` exists in three versions with different parameter lists — no args, boolean arg, String arg. The compiler picks the right one based on what you pass.

---

*Java OOP Project | Shape Hierarchy | All five OOP concepts demonstrated*
