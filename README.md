# Seatwork_DecoratorDesignPattern
Lab Seatwork 7 Decorator Pattern

# Customizing Coffee Orders

A popular coffee shop, **"Brewtiful,"** wants a flexible way to calculate the cost and list the ingredients of customized coffee orders. Customers can choose a basic coffee type and add various toppings or flavor shots, with the system supporting any combination of additions using the **Decorator Design Pattern**.

---

## Key Requirements

- **Core Component:** A basic coffee (e.g., Espresso, Black Coffee) with a base cost.
- **Dynamic Enhancements:** Additions like Milk, Sugar, Caramel Syrup, or Whipped Cream must be applied on top of the basic coffee.
- **Combinability:** Customers should be able to combine multiple additions (e.g., an Espresso with Milk and Caramel).
- **Interface Consistency:** All components (basic coffee and additions) share a common interface so that additions can wrap other additions or the base coffee.

---

## Implementation Structure (Coffee Shop)

### 1. The Component Interface
Defines the common operations for both the basic item and the decorators.
- **Interface:** `Coffee`
- **Operations:**
  - `getDescription()` — returns the ingredients
  - `getCost()` — returns the price

### 2. The Concrete Component
The original, basic object that will be decorated.
- **Class:** `BlackCoffee` (implements `Coffee`)
- **Implementation:**
  - `getDescription()`: returns `"Black Coffee"`
  - `getCost()`: returns `₱ 100.00`

### 3. The Decorator Abstraction
Ensures the decorator classes implement the `Coffee` interface and hold a reference to the `Coffee` object they are wrapping.
- **Abstract Class / Interface:** `CoffeeDecorator` (implements `Coffee`)
- **Implementation:** Holds a private `Coffee` object and uses a constructor/setter to wrap it. Methods typically invoke the wrapped object's method before appending their own enhancement.

### 4. The Concrete Decorators
Add specific features (cost and description) to the wrapped `Coffee

---
## UML DIAGRAM
<img width="1184" height="821" alt="deccorator pattern" src="https://github.com/user-attachments/assets/5d3dc6ac-7d68-4c82-a90c-14364d9662c4" />
