package com.example.structural;

import java.util.ArrayList;
import java.util.List;

/*
    Intent: Compose objects into tree structures to represent part-whole hierarchies. Composite
    lets clients treat individual objects and compositions of objects uniformly.
 */

public class CompositePattern {

    // Component interface
    public interface Employee {
        void showDetails();
    }

    // Leaf class
    public static class Developer implements Employee {
        private String name;
        private String position;

        public Developer(String name, String position) {
            this.name = name;
            this.position = position;
        }

        @Override
        public void showDetails() {
            System.out.println(name + " - " + position);
        }
    }

    // Composite class
    public static class Manager implements Employee {
        private String name;
        private List<Employee> teamMembers = new ArrayList<>();

        public Manager(String name) {
            this.name = name;
        }

        public void addEmployee(Employee employee) {
            teamMembers.add(employee);
        }

        @Override
        public void showDetails() {
            System.out.println("Manager: " + name);
            for (Employee emp : teamMembers) {
                emp.showDetails();
            }
        }
    }

}
