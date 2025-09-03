package com.example.creational;

/*
    Intent: Provide an interface for creating families of related
    or dependent objects without specifying their concrete classes.
 */

public class AbstractFactoryPattern {

    // Abstract Factory interface
    public interface AbstractFactory {
        Shape createShape();
    }

    // Concrete factory 1
    public static class RoundedShapeFactory implements AbstractFactory {
        @Override
        public Shape createShape() {
            return new RoundedRectangle();
        }
    }

    // Concrete factory 2
    public static class NormalShapeFactory implements AbstractFactory {
        @Override
        public Shape createShape() {
            return new Rectangle();
        }
    }

    // Abstract product
    public interface Shape {
        void draw();
    }

    // Concrete products
    public static class RoundedRectangle implements Shape {
        @Override
        public void draw() {
            System.out.println("Inside RoundedRectangle::draw() method.");
        }
    }

    public static class Rectangle implements Shape {
        @Override
        public void draw() {
            System.out.println("Inside Rectangle::draw() method.");
        }
    }
}
