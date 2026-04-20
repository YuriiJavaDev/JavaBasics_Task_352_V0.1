# Graphics Editor: Multi-Contract Design (JavaBasics_Task_352_V0.1)

## 📖 Description
Advanced graphics systems require objects to support various lifecycle actions beyond simple rendering. This project implements a **Multi-Contract Architectural Pattern**. By defining `Drawable` and `Erasable` as distinct interfaces, we follow the **Interface Segregation Principle**, ensuring that components only implement the behaviors they actually need. The `Sketch` class acts as a versatile canvas element that integrates both capabilities, allowing it to be managed by rendering engines and cleanup utilities alike.

## 📋 Requirements Compliance
- **Behavioral Segregation**: Defined two separate interfaces, `Drawable` and `Erasable`, to isolate different lifecycle actions.
- **Unified Implementation**: Created the `Sketch` class which implements both interfaces simultaneously.
- **Lifecycle Management**: Provided concrete logic for creation ("Drawing created") and removal ("Drawing erased").
- **Contract Fulfillment**: Demonstrated that a single object can satisfy multiple behavioral standards within a unified system.

## 🚀 Architectural Stack
- Java 8+ (Multiple Interface Implementation, Behavioral Contracts)

## 🏗️ Implementation Details
- **Drawable**: Interface defining the visualization contract.
- **Erasable**: Interface defining the cleanup/removal contract.
- **Sketch**: A concrete graphics element that supports its full lifecycle (drawing and erasing).
- **GraphicsLauncherApp**: The entry point for testing multi-contract behavior.

## 📋 Expected result
```text
Drawing created.
Drawing erased.
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_352/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── GraphicsLauncherApp.java
    │                 └── graphics/
    │                     ├── contracts/
    │                     │   ├── Drawable.java
    │                     │   └── Erasable.java
    │                     └── elements/
    │                         └── Sketch.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.graphics.elements.Sketch;

public class GraphicsLauncherApp {

    public static void main(String[] args) {

        Sketch sketch = new Sketch();

        sketch.draw();
        sketch.erase();
    }
}
```
```java
package com.yurii.pavlenko.graphics.contracts;

public interface Drawable {
    void draw();
}
```
```java
package com.yurii.pavlenko.graphics.contracts;

public interface Erasable {
    void erase();
}
```
```java
package com.yurii.pavlenko.graphics.elements;

import com.yurii.pavlenko.graphics.contracts.Drawable;
import com.yurii.pavlenko.graphics.contracts.Erasable;

public class Sketch implements Drawable, Erasable {

    @Override
    public void draw() {
        System.out.println("Drawing created.");
    }

    @Override
    public void erase() {
        System.out.println("Drawing erased.");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
