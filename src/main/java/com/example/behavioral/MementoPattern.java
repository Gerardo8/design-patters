package com.example.behavioral;

import java.util.ArrayList;
import java.util.List;

/*
    Intent: The Memento pattern provides the ability to restore an object's state to
    its previous state (undo/rollback) without revealing its implementation details.
 */

public class MementoPattern {

    // Originator
    static class Originator {
        private String state;

        public void setState(String state) {
            this.state = state;
        }

        public String getState() {
            return state;
        }

        public Memento saveStateToMemento() {
            return new Memento(state);
        }

        public void getStateFromMemento(Memento memento) {
            state = memento.getState();
        }
    }

    // Memento
    static class Memento {
        private String state;

        public Memento(String state) {
            this.state = state;
        }

        public String getState() {
            return state;
        }
    }

    // Caretaker
    static class Caretaker {
        private List<Memento> mementoList = new ArrayList<>();

        public void addMemento(Memento state) {
            mementoList.add(state);
        }

        public Memento getMemento(int index) {
            return mementoList.get(index);
        }
    }

    // Client code using Memento pattern
    public static class MementoPatternExample {
        public static void main(String[] args) {
            Originator originator = new Originator();
            Caretaker caretaker = new Caretaker();

            originator.setState("State 1");
            caretaker.addMemento(originator.saveStateToMemento());

            originator.setState("State 2");
            caretaker.addMemento(originator.saveStateToMemento());

            originator.setState("State 3");
            System.out.println("Current state: " + originator.getState());

            originator.getStateFromMemento(caretaker.getMemento(1));
            System.out.println("Restored state: " + originator.getState());
        }
    }

}
