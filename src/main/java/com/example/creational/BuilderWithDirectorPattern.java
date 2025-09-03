package com.example.creational;

/*
    Intent: Separate the construction of a complex object from its representation,
    allowing the same construction process to create different representations.
 */

public class BuilderWithDirectorPattern {

    public static class Product {
        private String partA;
        private String partB;
        private String partC;

        public void setPartA(String partA) {
            this.partA = partA;
        }

        public void setPartB(String partB) {
            this.partB = partB;
        }

        public void setPartC(String partC) {
            this.partC = partC;
        }

        // Other methods
    }

    public interface Builder {
        void buildPartA();
        void buildPartB();
        void buildPartC();
        Product getResult();
    }

    public static class ConcreteBuilder implements Builder {
        private final Product product = new Product();

        @Override
        public void buildPartA() {
            product.setPartA("Part A built");
        }

        @Override
        public void buildPartB() {
            product.setPartB("Part B built");
        }

        @Override
        public void buildPartC() {
            product.setPartC("Part C built");
        }

        @Override
        public Product getResult() {
            return product;
        }
    }

    public static class Director {
        private final Builder builder;

        public Director(Builder builder) {
            this.builder = builder;
        }

        public Product construct() {
            builder.buildPartA();
            builder.buildPartB();
            builder.buildPartC();
            return builder.getResult();
        }
    }

}
