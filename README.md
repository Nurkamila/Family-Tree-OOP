# Family Tree Management System

## Project Overview

This is a comprehensive **Family Tree Management System** built in Java that allows users to create, manage, and traverse family relationships. The system supports adding people, establishing parent-child relationships, managing marriages and divorces, and searching through the family tree using different traversal strategies.

## Features

### Core Functionality
- **Person Management**: Add adults and minors with unique IDs, names, gender, birth/death years
- **Family Relationships**: Establish parent-child relationships with cycle prevention
- **Marriage Management**: Record marriages and divorces with validation
- **Smart Classification**: Automatically categorizes people as Adult or Minor based on age
- **Life Stage Tracking**: Determines life stages (Toddler, Child, Teenager, Young Adult, Middle-aged, Senior)
- **Family Search**: Find descendants and ancestors of any person
- **Tree Traversal**: View family tree using Breadth-First Search (BFS) or Depth-First Search (DFS)

### Validation & Safety
- Prevents invalid dates (death before birth, future birth dates)
- Prevents circular family relationships
- Validates marriage eligibility (age, marital status, alive status)
- Limits to 2 parents per person
- Unique ID generation for each person

## OOP Concepts and Design Patterns

### 1. **Encapsulation**
- **Where**: All classes (`Person`, `Marriage`, `FamilyTree`, etc.)
- **How**: Private attributes with public getter/setter methods
- **Example**: `Person` class has private fields (`id`, `fullName`, `gender`) with controlled access through methods

### 2. **Inheritance**
- **Where**: `Person` (abstract) → `Adult`, `Minor` (concrete)
- **How**: Abstract `Person` class defines common behavior; subclasses implement specific logic
- **Example**:
    - `Person.canMarry()` - abstract method
    - `Adult.canMarry()` - returns true if age ≥ 18 and alive
    - `Minor.canMarry()` - always returns false

### 3. **Polymorphism**
- **Where**: `Person` hierarchy, strategy pattern implementations
- **How**: Abstract methods overridden in subclasses, interface implementations
- **Example**:
    - `getLifeStage()` returns different stages based on actual type (Adult/Minor)
    - `TraversalStrategy.traverse()` behaves differently for BFS vs DFS

### 4. **Abstraction**
- **Where**: `Person` abstract class, `FamilyComponent` and `TraversalStrategy` interfaces
- **How**: Defines contracts without implementation details
- **Example**: `FamilyComponent` defines `display()`, `getChildren()`, `getPerson()` without specifying how

### 5. **Composition**
- **Where**: `FamilyTree` contains `PersonFactory`, `Marriage`, `PersonNode`
- **How**: Has-a relationships where one class contains instances of others
- **Example**: `FamilyTree` has a `PersonFactory` and manages collections of `Person` and `Marriage`

---

## Design Patterns Used

### 1. **Composite Pattern** 🌳
**Purpose**: Treat individual objects and compositions uniformly in tree structures

**Implementation**:
- **Component Interface**: `FamilyComponent`
    - Defines: `display()`, `getChildren()`, `getPerson()`
- **Leaf/Composite**: `PersonNode`
    - Implements `FamilyComponent`
    - Contains a `Person` and list of child `FamilyComponent` objects
    - Method: `addChild(FamilyComponent)` to build tree structure

**Benefit**: Allows recursive traversal of family tree hierarchy

---

### 2. **Strategy Pattern** 🔄
**Purpose**: Define a family of algorithms and make them interchangeable

**Implementation**:
- **Strategy Interface**: `TraversalStrategy`
    - Defines: `traverse(FamilyComponent): List<Person>`
- **Concrete Strategies**:
    - `BFSTraversal` - implements breadth-first search using a queue
    - `DFSTraversal` - implements depth-first search using a stack
- **Context**: `FamilyTree`
    - Method: `traverse(TraversalStrategy)` accepts any strategy implementation

**Benefit**: Easy to switch between different traversal algorithms at runtime

---

### 3. **Factory Pattern** 🏭
**Purpose**: Create objects without specifying exact class

**Implementation**:
- **Factory Class**: `PersonFactory`
    - Method: `createPerson(fullName, gender, birthYear, deathYear)`
    - Logic: Calculates age and returns `Adult` or `Minor` instance
    - Manages: Auto-incrementing ID generation (P001, P002, etc.)

**Benefit**: Centralizes object creation logic and automatic ID management

---

## Project Structure

Midterm/ ├── src/ │ ├── Main.java # Entry point │ ├── CLI.java # Command-line interface │ ├── Person.java # Abstract base class │ ├── Adult.java # Concrete person class │ ├── Minor.java # Concrete person class │ ├── Gender.java # Enum │ ├── PersonFactory.java # Factory pattern │ ├── Marriage.java # Marriage relationship │ ├── FamilyComponent.java # Composite pattern interface │ ├── PersonNode.java # Composite pattern implementation │ ├── FamilyTree.java # Main data structure │ ├── TraversalStrategy.java # Strategy pattern interface │ ├── BFSTraversal.java # Concrete strategy │ ├── DFSTraversal.java # Concrete strategy │ └── family_tree.puml # UML diagram └── README.md


---

## How to Run the Program

### Prerequisites
- Java JDK 23 (or compatible version)
- Command line / Terminal access

### Compilation

Navigate to the project directory and compile:

```bash
cd Midterm
javac -d bin src/*.java
```

java -cp bin Main

=== Family Tree Manager ===
1. Add Person
2. Add Child Relationship
3. Add Marriage
4. Divorce Marriage
5. Search Person
6. Display Family Tree
7. Exit
   Enter your choice:

Enter your choice: 1
Enter full name: John Smith
Enter gender (MALE/FEMALE/OTHER): MALE
Enter birth year: 1980
Enter death year (or 0 if alive): 0

✓ Person added successfully: P001 John Smith (b.1980)
Life stage: Middle-aged
Can marry: true

Enter your choice: 2
Enter parent ID: P001
Enter child ID: P002