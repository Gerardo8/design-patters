package com.example.structural;

import java.util.HashMap;
import java.util.Map;

/*
    Intent: The Flyweight pattern is used to minimize memory usage or computational expenses by
    sharing as much data as possible with similar objects.
 */

public class FlyweightPattern {

    // Flyweight interface
    interface Shape {
        void draw();
    }

    // Concrete Flyweight
    static class Circle implements Shape {
        private String color;
        private int radius;

        public Circle(String color) {
            this.color = color;
        }

        public void setRadius(int radius) {
            this.radius = radius;
        }

        @Override
        public void draw() {
            System.out.println("Circle: Draw() [Color : " + color + ", Radius : " + radius);
        }
    }

    // Flyweight factory
    static class ShapeFactory {
        private static final Map<String, Shape> circleMap = new HashMap<>();

        public static Shape getCircle(String color) {
            Circle circle = (Circle) circleMap.get(color);

            if (circle == null) {
                circle = new Circle(color);
                circleMap.put(color, circle);
                System.out.println("Creating circle of color : " + color);
            }

            return circle;
        }
    }

    // Client code using Flyweight pattern
    public static class FlyweightPatternExample {
        private static final String[] colors = { "Red", "Green", "Blue", "White", "Black" };

        public static void main(String[] args) {
            for (int i = 0; i < 20; ++i) {
                Circle circle = (Circle) ShapeFactory.getCircle(getRandomColor());
                circle.setRadius(100);
                circle.draw();
            }
        }

        private static String getRandomColor() {
            return colors[(int) (Math.random() * colors.length)];
        }
    }

}
