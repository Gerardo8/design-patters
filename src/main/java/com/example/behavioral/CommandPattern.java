package com.example.behavioral;

/*
    Intent: Encapsulate a request as an object, thereby letting you parameterize clients with different requests,
    queue or log requests, and support undoable operations.
 */

public class CommandPattern {

    // Command interface
    public interface Command {
        void execute();
    }

    // Receiver
    public static class Light {
        public void on() {
            System.out.println("Light is on");
        }

        public void off() {
            System.out.println("Light is off");
        }
    }

    // Concrete command classes
    public static class LightOnCommand implements Command {
        private Light light;

        public LightOnCommand(Light light) {
            this.light = light;
        }

        @Override
        public void execute() {
            light.on();
        }
    }

    public static class LightOffCommand implements Command {
        private Light light;

        public LightOffCommand(Light light) {
            this.light = light;
        }

        @Override
        public void execute() {
            light.off();
        }
    }

    // Invoker
    public static class RemoteControl {
        private Command command;

        public void setCommand(Command command) {
            this.command = command;
        }

        public void pressButton() {
            command.execute();
        }
    }

}
