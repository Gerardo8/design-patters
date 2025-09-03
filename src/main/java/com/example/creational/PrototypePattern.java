package com.example.creational;

/*
    Intent: Specify the kinds of objects to create using a
    prototypical instance, and create new objects by copying this prototype.
 */

public class PrototypePattern {

    // Prototype interface
    public interface Prototype {
        Prototype clone();
    }

    // Concrete prototype
    public static class ConcretePrototype implements Prototype {
        private String property;

        public ConcretePrototype(String property) {
            this.property = property;
        }

        @Override
        public Prototype clone() {
            return new ConcretePrototype(this.property);
        }

        // Other methods
    }

    // Client code
    public static class Client {
        public static void main(String[] args) {
            ConcretePrototype prototype = new ConcretePrototype("Initial property value");
            ConcretePrototype clonedPrototype = (ConcretePrototype) prototype.clone();

            // Additional operations
        }
    }

}
