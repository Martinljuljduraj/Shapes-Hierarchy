This project implements a clean, extensible hierarchy of geometric shapes to demonstrate core object‑oriented programming concepts in Java. It uses abstraction, inheritance, and polymorphism to model different shapes and compute their areas and perimeters through a shared interface.

At the top of the hierarchy is an abstract Shape class that defines the common structure for all shapes. Subclasses such as Circle, Quadrilateral, Rectangle, and Parallelogram each provide their own implementations of area() and perimeter(), showcasing how behavior can vary across related types.

A ShapeCollection class stores multiple shapes in an array and processes them polymorphically, allowing the program to treat all shapes uniformly while still invoking the correct overridden methods. Finally, the driver ties everything together by instantiating a collection of shapes and printing their details, areas, and perimeters.
