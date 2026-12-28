# 🍔 STACK — Restaurant Ordering System

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![HSQLDB](https://img.shields.io/badge/Database-HSQLDB-blue?style=flat)
![Design Patterns](https://img.shields.io/badge/Architecture-GoF%20Patterns-success?style=flat)

**STACK** is a restaurant ordering system built for a Software Design Patterns course project. It demonstrates the practical application of **Creational, Structural, and Behavioral GoF Design Patterns** across a unified ordering backend, CLI interface, HSQLDB database, and lightweight Web UI (`index.html` & `admin.html`).

---

## ✨ Key Features

- **Custom Meal Building:** Build burgers, drinks, and fries step-by-step with custom sizes (`S`, `M`, `L`) and ingredients.
- **Combo Meals:** Treat individual items and full combo meals uniformly using a tree structure.
- **Dynamic Add-ons:** Add extra cheese, special sauce, or remove ingredients on the fly without modifying base menu classes.
- **Flexible Checkout:** Switch between cash and credit card payments at runtime.
- **Real-time Order Notifications:** Automatically notify kitchen staff and wait staff on order status updates.
- **Order History & Undo:** Save and restore order states (cancel/restore support).
- **Web Interface & Admin Panel:** Local HTTP server (`WebServer.java`) serving customer ordering UI and admin management page backed by HSQLDB.

---

## 🧩 Design Patterns Used

| Category | Pattern | Implementation Classes | Purpose |
| :--- | :--- | :--- | :--- |
| **Creational** | **Builder** | `BurgerBuilder`, `DrinkBuilder`, `FriesBuilder` (`*API`) | Step-by-step construction of customizable menu items |
| **Creational** | **Factory Method** | `BurgerBuilderFactory`, `DrinkBuilderFactory`, `FriesBuilderFactory` (`*API`) | Encapsulates creation of item builders |
| **Creational** | **Singleton** | `SingletonBurgerBuilderFactoryEnum`, `SingletonDrinkBuilderFactoryEnum`, `SingletonFriesBuilderFactoryEnum` | Single shared enum instance for each builder factory |
| **Structural** | **Composite** | `MenuComponentAPI`, `MenuItemAPI`, `ComboMeal` | Uniform handling of single items and nested combo meals |
| **Structural** | **Decorator** | `OrderItemDecoratorAPI`, `ExtraCheeseDecorator`, `SpecialSauceDecorator`, `RemovedIngredientsDecorator` | Dynamically wraps items to adjust price and description |
| **Behavioral** | **Strategy** | `PaymentStrategyAPI`, `CashPayment`, `CreditCardPayment`, `PaymentProcessor` | Interchangeable payment methods at runtime |
| **Behavioral** | **Observer** | `OrderObservableAPI`, `OrderObserverAPI`, `KitchenStaff`, `WaitStaff` | Notifies kitchen and wait staff when order state changes |
| **Behavioral** | **Memento** | `OrderMemento`, `OrderHistory` | Saves and restores previous order states (undo/restore) |

---

## 📁 Project Structure

```text
├── DEFENSE/                    # Presentation PDF & demo video
│   ├── presentation_restaurant.pdf
│   └── video.mp4
├── *.java                      # Java source files (models, patterns, WebServer, CLI)
├── index.html & admin.html     # Customer UI & Admin panel
├── *.jpg                       # Menu item photos & founders.jpg
├── hsqldb.jar, schema.sql      # HSQLDB database files & schema
├── START_STACK.command         # One-click macOS launch script
├── .gitignore
└── README.md
```

---

## 🚀 How to Run

### Option 1: macOS (Quick Start)
Run the included launch script from the project root:
```bash
chmod +x START_STACK.command
./START_STACK.command
```

### Option 2: Manual Compile & Run
```bash
# Compile Java files with HSQLDB on the classpath
javac -cp .:hsqldb.jar *.java

# Run the Web Server
java -cp .:hsqldb.jar WebServer

# Or run the CLI system
java -cp .:hsqldb.jar RestaurantOrderingSystems
```

Once the server is running:
- **Customer UI:** `http://localhost:8080/index.html` *(check `WebServer.java` for the exact port)*
- **Admin Panel:** `http://localhost:8080/admin.html`

---

## 📎 Defense Materials

- **Presentation:** [`DEFENSE/presentation_restaurant.pdf`](DEFENSE/presentation_restaurant.pdf)
- **Demo Video:** [`DEFENSE/video.mp4`](DEFENSE/video.mp4)

---

## 👥 Team

- Developed by the **STACK** team for the Design Patterns course.
