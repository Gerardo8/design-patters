package com.example.behavioral;

/*
 * Intent: The State pattern allows an object to alter
 * its behavior when its internal state changes. The object will appear to change its class.
 */

public class StatePattern {

    // Context
    static class Context {
        private State state;

        public Context() {
            state = null;
        }

        public void setState(State state) {
            this.state = state;
        }

        public State getState() {
            return state;
        }
    }

    // State interface
    interface State {
        void doAction(Context context);
    }

    // Concrete states
    static class StartState implements State {
        @Override
        public void doAction(Context context) {
            System.out.println("Player is in start state");
            context.setState(this);
        }

        public String toString() {
            return "Start State";
        }
    }

    static class StopState implements State {
        @Override
        public void doAction(Context context) {
            System.out.println("Player is in stop state");
            context.setState(this);
        }

        public String toString() {
            return "Stop State";
        }
    }

    // Client code using State pattern
    public static class StatePatternExample {
        public static void main(String[] args) {
            final Context context = new Context();

            StartState startState = new StartState();
            startState.doAction(context);

            System.out.println(context.getState().toString());

            StopState stopState = new StopState();
            stopState.doAction(context);

            System.out.println(context.getState().toString());
        }
    }

}
