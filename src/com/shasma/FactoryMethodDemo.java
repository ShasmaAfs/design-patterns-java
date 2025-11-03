package com.shasma;

// Step 1: Create the Shape interface
interface Shape {
    void draw();
}

// Step 2: Implement different Shape classes
class Circle implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Circle");
    }
}

class Rectangle implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

class Square implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Square");
    }
}

// Step 3: Create the Factory class
class ShapeFactory {
    // Factory method that returns a Shape based on input type
    public Shape getShape(String type) {
        if (type == null) {
            return null;
        }
        switch (type.toLowerCase()) {
            case "circle":
                return new Circle();
            case "rectangle":
                return new Rectangle();
            case "square":
                return new Square();
            default:
                System.out.println("Unknown shape type!");
                return null;
        }
    }
}

// Step 4: Main class to test it
public class FactoryMethodDemo {
    public static void main(String[] args) {
        ShapeFactory factory = new ShapeFactory();

        // Create shapes using factory instead of 'new'
        Shape circle = factory.getShape("circle");
        Shape rectangle = factory.getShape("rectangle");
        Shape square = factory.getShape("square");

        // Draw them
        if (circle != null) circle.draw();
        if (rectangle != null) rectangle.draw();
        if (square != null) square.draw();
    }
}
