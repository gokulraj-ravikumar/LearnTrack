# Design Notes

### 1. Why ArrayList instead of Array?
We chose `ArrayList` over primitive arrays because the number of students, courses, and enrollments is dynamic. We do not know the fixed size at the start of the application. `ArrayList` allows us to:
* Dynamically add elements without managing index pointers manually.
* Use built-in methods like `.isEmpty()`, `.add()`, and loops easily.
* Avoid `ArrayIndexOutOfBoundsException` during standard insertion operations.

### 2. Static Members Usage
We used `static` members primarily in the `IdGenerator` utility class.
* **Why?** The ID counters (`studentIDCounter`, `courseIDCounter`) must be shared across the entire application lifespan to ensure unique IDs for every new object created. If these were instance variables, every new generator object would reset the count to 0.

### 3. Inheritance Implementation
We introduced a base class `Person` which holds common fields: `id`, `firstName`, `lastName`, and `email`.
* **Classes Involved:** `Student` extends `Person`, `Trainer` extends `Person`.
* **Gain:** This promotes code reusability (DRY Principle). We only define the name and email logic once in `Person`, and `Student` inherits it automatically. It also allows us to treat different user types polymorphically if needed in the future.