# Event Organizer: Sorted Unique Sets (JavaBasics_Task_451_V0.1)

## 📖 Description
In event management, maintaining a clean and ordered guest list is essential for check-in efficiency. This project demonstrates the usage of **TreeSet**, a collection that implements the `SortedSet` interface. Unlike a standard `HashSet`, a `TreeSet` automatically maintains its elements in their natural order (alphabetical for Strings). Additionally, it strictly enforces uniqueness, ensuring that each attendee is listed only once. This project covers collection initialization, data insertion, and verifying the sorted, duplicate-free output.

## 📋 Requirements Compliance
- **Automatic Alphabetical Order**: Utilized `TreeSet` to ensure "Alexey", "Boris", and "Victor" are sorted correctly regardless of insertion order.
- **Uniqueness Guarantee**: Leveraged the `Set` property to prevent any potential duplicate entries.
- **Efficient Data Handling**: Used a specialized data structure to avoid manual sorting (`Collections.sort()`).
- **Clean Code Principles**: Applied descriptive variable names and followed a modular project structure.

## 🚀 Architectural Stack
- Java 8+ (Collections Framework, TreeSet)

## 🏗️ Implementation Details
- **EventManagerApp**: The main class responsible for managing the guest registry and displaying the sorted list.

## 📋 Expected result
```text
[Alexey, Boris, Victor]
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_451/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── EventManagerApp.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import java.util.Set;
import java.util.TreeSet;

public class EventManagerApp {

    public static void main(String[] args) {

        Set<String> attendees = new TreeSet<>();

        attendees.add("Boris");
        attendees.add("Alexey");
        attendees.add("Victor");

        System.out.println(attendees);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
