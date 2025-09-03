package com.example.behavioral;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/*
    Intent: The Iterator pattern provides a way to access elements of an aggregate object
    sequentially without exposing its underlying representation.
 */

public class IteratorPattern {

    // Aggregate interface
    interface Container<T> {
        Iterator<T> getIterator();
    }

    // Concrete aggregate
    static class NameRepository<T> implements Container<T> {
        private List<String> names = new ArrayList<>();

        public void addName(String name) {
            names.add(name);
        }

        @Override
        public Iterator<T> getIterator() {
            return new NameIterator();
        }

        // Concrete iterator
        private class NameIterator implements Iterator<T> {
            private int index;

            @Override
            public boolean hasNext() {
                return index < names.size();
            }

            @Override
            public T next() {
                if (this.hasNext()) {
                    return (T) names.get(index++);
                }
                return null;
            }
        }
    }

    // Client code using Iterator pattern
    public static class IteratorPatternExample {
        public static void main(String[] args) {
            final NameRepository<String> namesRepository = new NameRepository<>();
            namesRepository.addName("John");
            namesRepository.addName("Doe");
            namesRepository.addName("Jane");

            final Iterator<String> iterator = namesRepository.getIterator();
            while (iterator.hasNext()) {
                String name = iterator.next();
                System.out.println("Name: " + name);
            }
        }
    }

}
