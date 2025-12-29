# Vehicle Management System

## A. Project Overview
### Purpose
This project demonstrates Object-Oriented Programming principles including inheritance, composition, aggregation, and abstraction through a Vehicle Management System.

### Description
The system manages different types of vehicles (Car, Motorcycle, Truck) and their drivers. It uses:
- **Inheritance**: All vehicle types inherit from an abstract `Vehicle` class
- **Composition**: Each vehicle has a driver (strong relationship)
- **Aggregation**: One driver can be associated with multiple vehicles (weak relationship)
- **Abstraction**: Abstract methods force subclasses to implement specific behaviors

---

## B. Class Hierarchy

### Superclass and Subclasses explanation

**Vehicle (Abstract Superclass)**
- Serves as a blueprint for all vehicle types
- Can not be instantiated directly (`new Vehicle()` would cause an error)
- Contains common fields `brand`, `year`, and `driver`
- Defines abstract methods that all subclasses must implement

**Subclasses:**
1. **Car** - Extends Vehicle, adds `doors`and `fuelType`
2. **Motorcycle** - Extends Vehicle, adds `hasSidecar`
3. **Truck** - Extends Vehicle, adds `capacity` and `numAxles`

All subclasses use `super(brand, year)` to initialize parent class fields.

---

### Overridden methods description

Each subclass overrides three methods:

1. **startEngine()** - Customized for each vehicle type:
- Car: "Car engine started: Vroom vroom!"
- Motorcycle: "Motorcycle engine started: Brrrm! Brrrm!"
- Truck: "Truck engine started: Rumble rumble!"

2. **stopEngine()** - Simple stop message for each type
3. **displayInfo()** - Calls `super.displayInfo()` first (to print brand/year), then adds vehicle-specific details like doors, capacity, or sidecar status

---

### Access modifiers explanation
**Protected fields** (`brand`, `year`):
- Accessible for subclasses (Car, Motorcycle, Truck)
- Allows direct access without getters
- Example: Truck can directly use `brand` in its methods


**Private fields** (`driver` in Vehicle, specific fields in subclasses):
- Only accessible within the class itself
- Enforces encapsulation
- Driver is accessed through `getDriver()` and `setDriver()` methods


**Public methods**:
- Constructor, abstract methods, and utility methods
- Accessible from anywhere (Main.java uses them)

---

## C. Instructions to Compile and Run

### Project Structure
```
assignment2-vehicle-system/
├── src/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── Driver.java
│   └── Main.java
├── docs/
│   ├── screenshots/
│   │   ├── output-part1.png
│   │   └── output-part2.png
│   ├── uml-diagram-part1.png
│   ├── uml-diagram-part2.png
│   └── uml-diagram-part3.png
├── out/
│   └── production/
├── README.md
└── .gitignore
```

### Compilation
```bash
cd src
javac *.java
```

### Execution
```bash
java Main
```
## D. Screenshots

### Program Output
![Program Output](docs/screenshots/output-part1.png)
![Program Output](docs/screenshots/output-part2.png)

## E. Reflection
### How Inheritance Simplified the Design
Inheritance allowed me to define common vehicle properties (brand, year) and behaviors (displayInfo) once in the Vehicle superclass, avoiding code duplication across Car, Motorcycle, and Truck classes. This made the code more maintainable and easier to extend with new vehicle types.

### How Method Overriding Helped Customize Behavior
Method overriding enabled each vehicle type to have unique engine start/stop sounds while maintaining a consistent interface. The polymorphic behavior allowed the main program to process different vehicle types uniformly through the Vehicle array, demonstrating the power of abstraction.

### Challenges with Access Modifiers
Using `protected` access for brand and year was initially confusing because it's less restrictive than `private` but more restrictive than `public`. I learned that `protected` is ideal for fields that subclasses need direct access to. The default (package-private) modifier would limit access to classes in the same package, which could be useful for larger projects with multiple packages.








