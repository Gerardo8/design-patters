package com.example.behavioral;


/*
 * Intent: The Visitor pattern allows adding new operations
 * to existing object structures without modifying those structures.
*/

public class VisitorPattern {

    // Element interface
    interface ComputerPart {
        void accept(ComputerPartVisitor visitor);
    }

    // Concrete elements
    static class Keyboard implements ComputerPart {
        @Override
        public void accept(ComputerPartVisitor visitor) {
            visitor.visit(this);
        }
    }

    static class Monitor implements ComputerPart {
        @Override
        public void accept(ComputerPartVisitor visitor) {
            visitor.visit(this);
        }
    }

    static class Mouse implements ComputerPart {
        @Override
        public void accept(ComputerPartVisitor visitor) {
            visitor.visit(this);
        }
    }

    static class Computer implements ComputerPart {
        ComputerPart[] parts;

        public Computer() {
            parts = new ComputerPart[] {new Mouse(), new Keyboard(), new Monitor()};
        }

        @Override
        public void accept(ComputerPartVisitor visitor) {
            for (int i = 0; i < parts.length; i++) {
                parts[i].accept(visitor);
            }
            visitor.visit(this);
        }
    }

    // Visitor interface
    interface ComputerPartVisitor {
        void visit(Computer computer);
        void visit(Mouse mouse);
        void visit(Keyboard keyboard);
        void visit(Monitor monitor);
    }

    // Concrete visitor
    static class ComputerPartDisplayVisitor implements ComputerPartVisitor {
        @Override
        public void visit(Computer computer) {
            System.out.println("Displaying Computer.");
        }

        @Override
        public void visit(Mouse mouse) {
            System.out.println("Displaying Mouse.");
        }

        @Override
        public void visit(Keyboard keyboard) {
            System.out.println("Displaying Keyboard.");
        }

        @Override
        public void visit(Monitor monitor) {
            System.out.println("Displaying Monitor.");
        }
    }

    // Client code using Visitor pattern
    public static class VisitorPatternExample {
        public static void main(String[] args) {
            ComputerPart computer = new Computer();
            computer.accept(new ComputerPartDisplayVisitor());
        }
    }

}
