package com.example.behavioral;

/*
    Intent: Define the skeleton of an algorithm in a method, deferring some
    steps to subclasses. Template Method lets subclasses
    redefine certain steps of an algorithm without changing its structure.
 */

public class TemplateMethodPattern {

    abstract static class Game {
        abstract void initialize();
        abstract void startPlay();
        abstract void endPlay();

        // Template method
        public final void play() {
            // Initialize the game
            initialize();

            // Start the game
            startPlay();

            // End the game
            endPlay();
        }
    }

    public static class Cricket extends Game {
        @Override
        void initialize() {
            System.out.println("Cricket Game Initialized! Start playing.");
        }

        @Override
        void startPlay() {
            System.out.println("Cricket Game Started. Enjoy the game!");
        }

        @Override
        void endPlay() {
            System.out.println("Cricket Game Finished!");
        }
    }

    public static class Football extends Game {
        @Override
        void initialize() {
            System.out.println("Football Game Initialized! Start playing.");
        }

        @Override
        void startPlay() {
            System.out.println("Football Game Started. Enjoy the game!");
        }

        @Override
        void endPlay() {
            System.out.println("Football Game Finished!");
        }
    }

}
