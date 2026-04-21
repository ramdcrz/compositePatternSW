# compositePatternSW
**Lab Seatwork 8: Restaurant Menu Management with the Composite Pattern**

This project demonstrates the application of the **Composite Design Pattern** in a restaurant Point-of-Sale (POS) menu system. The menu is hierarchical, so both individual items and nested categories can be treated uniformly through a common interface while still supporting price calculation and formatted printing.

## Problem Statement

A local restaurant is modernizing its POS system and needs a backend application to manage a dynamic digital menu. Unlike a simple flat list, this menu is hierarchical.

The menu must support:

- Standard individual items, such as a `Classic Burger` for `₱250.00`
- Menu categories that bundle items together, such as a `Barkada Solo Meal`
- Nested categories or combos that can contain other categories or items
- A single method call for calculating the price of any menu entry, whether it is one item or a large composite bundle

This design solves the problem by using the **Composite Pattern**, where leaf objects and composite objects share the same interface and can be processed through the same operations.

## Project Structure

```
/compositePatternSW/
├── README.md
├── MenuComponent.java
├── MenuCategory.java
├── MenuItem.java
└── RestoApp.java
```

## Composite Pattern Implementation

### 1. `MenuComponent` Interface
Defines the contract for all menu elements.

**Key Methods:**
- `double getPrice()` returns the price in pesos
- `void print()` displays the details of the menu entry

### 2. `MenuItem` Leaf
Represents an individual menu item.

**Attributes:**
- `String name`
- `double price`

**Behavior:**
- `getPrice()` returns the stored item price
- `print()` displays the item as ` - [Name]: ₱[Price]`

### 3. `MenuCategory` Composite
Represents a category or combo that can contain other menu components.

**Attribute:**
- `List<MenuComponent> menuComponents`

**Behavior:**
- `getPrice()` iterates through all children and sums their prices
- `print()` prints the category name and then calls `print()` on all children

### 4. `RestoApp` Client
Builds the menu structure and demonstrates the Composite Pattern in action.

**Menu Setup:**
- `Classic Burger` - `₱250.00`
- `Large Fries` - `₱85.00`
- `Root Beer` - `₱60.00`
- `Barkada Solo Meal` containing the burger, fries, and soda
- `Vanilla Sundae` - `₱45.00`
- `Main Menu` containing the `Barkada Solo Meal` and `Vanilla Sundae`

## Execution Flow

1. Create leaf items for the burger, fries, soda, and sundae
2. Create the `Barkada Solo Meal` composite and add the burger, fries, and soda
3. Create the `Main Menu` composite and add the meal bundle and sundae
4. Call `print()` on the main menu to display the hierarchy
5. Call `getPrice()` on the main menu to calculate the total menu value

## Sample Output

```text
--- MAIN MENU ---

--- BARKADA SOLO MEAL ---
  - Classic Burger: ₱250.00
  - Large Fries: ₱85.00
  - Root Beer: ₱60.00
  - Vanilla Sundae: ₱45.00

==============================
Total Menu Value: ₱440.00
```

## Benefits of the Composite Pattern

- Treats individual items and grouped menu entries through the same interface
- Supports nested menu structures without changing client code
- Keeps price calculation centralized in the composite structure
- Makes the menu easy to extend with new items or categories
- Matches the structure of real restaurant bundles and value meals

## How to Run

Compile and run the application from the project root:

```bash
javac -d . MenuComponent.java MenuCategory.java MenuItem.java RestoApp.java
java labSeatwork8.RestoApp
```

You can also run `RestoApp.java` from your preferred Java IDE.

## Learning Objectives

This assignment demonstrates:

- The Composite design pattern in Java
- Shared behavior between leaf and composite objects
- Recursive price aggregation across nested menu structures
- Menu rendering through a common abstraction
- Clean separation between menu creation and menu behavior

## UML Diagram
![alt text](https://github.com/ramdcrz/compositePatternSW/blob/main/compositePatternSW_UML.png)
