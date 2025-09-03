package com.example.creational;

/*
    Intent: Separate the construction of a complex object from its representation,
    allowing the same construction process to create different representations.

 */

public class BuilderPattern {
    public static class Car {

        private String make;
        private String model;
        private int year;

        public Car(String make, String model, int year) {
            this.make = make;
            this.model = model;
            this.year = year;
        }

        // Getters and setters
    }

    public static class CarBuilder {
        private String make;
        private String model;
        private int year;

        public CarBuilder setMake(String make) {
            this.make = make;
            return this;
        }

        public CarBuilder setModel(String model) {
            this.model = model;
            return this;
        }

        public CarBuilder setYear(int year) {
            this.year = year;
            return this;
        }

        public Car build() {
            return new Car(make, model, year);
        }
    }

}
