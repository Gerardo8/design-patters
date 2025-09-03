package com.example.behavioral;

import java.util.ArrayList;
import java.util.List;

/*
    Intent: Define a one-to-many dependency between objects where one object changes
    state, and all its dependents are notified and updated automatically.
 */

public class ObserverPattern {

    interface Observer {
        void update();
    }

    static class Subject {
        private final List<Observer> observers = new ArrayList<>();

        void attach(Observer observer) {
            observers.add(observer);
        }

        void notifyAllObservers() {
            for (Observer observer : observers) {
                observer.update();
            }
        }
    }

    static class ConcreteObserver implements Observer {
        @Override
        public void update() {
            System.out.println("Observer notified");
        }
    }

    public static class ObserverPatternDemo {
        public static void main(String[] args) {
            Subject subject = new Subject();
            ConcreteObserver observer = new ConcreteObserver();

            subject.attach(observer);
            subject.notifyAllObservers();
        }
    }

}
