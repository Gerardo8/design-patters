package com.example.behavioral;

import java.util.ArrayList;
import java.util.List;

/*
    Intent: The Mediator pattern defines an object that encapsulates how a set of objects interact. It promotes
    loose coupling by keeping objects from referring to each other explicitly.
 */

public class MediatorPattern {

    // Mediator interface
    interface ChatMediator {
        void sendMessage(String message, User user);
        void addUser(User user);
    }

    // Concrete mediator
    static class ChatMediatorImpl implements ChatMediator {
        private List<User> users;

        public ChatMediatorImpl() {
            this.users = new ArrayList<>();
        }

        @Override
        public void addUser(User user) {
            this.users.add(user);
        }

        @Override
        public void sendMessage(String message, User user) {
            for (User u : this.users) {
                if (u != user) {
                    u.receive(message);
                }
            }
        }
    }

    // Colleague interface
    abstract static class User {
        protected ChatMediator mediator;
        protected String name;

        public User(ChatMediator mediator, String name) {
            this.mediator = mediator;
            this.name = name;
        }

        public abstract void send(String message);
        public abstract void receive(String message);
    }

    // Concrete colleague
    static class ChatUser extends User {
        public ChatUser(ChatMediator mediator, String name) {
            super(mediator, name);
        }

        @Override
        public void send(String message) {
            System.out.println(this.name + " sending message: " + message);
            mediator.sendMessage(message, this);
        }

        @Override
        public void receive(String message) {
            System.out.println(this.name + " received message: " + message);
        }
    }

    // Client code using Mediator pattern
    public static class MediatorPatternExample {
        public static void main(String[] args) {
            ChatMediator mediator = new ChatMediatorImpl();

            User user1 = new ChatUser(mediator, "User 1");
            User user2 = new ChatUser(mediator, "User 2");
            User user3 = new ChatUser(mediator, "User 3");

            mediator.addUser(user1);
            mediator.addUser(user2);
            mediator.addUser(user3);

            user1.send("Hello from User 1!");
        }
    }

}
