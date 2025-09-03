package com.example.behavioral;

/*
    Intent: The Interpreter pattern defines a grammatical representation for a
    language and provides an interpreter to interpret sentences in the language.
 */

public class InterpreterPattern {

    // Abstract expression
    public interface Expression {
        boolean interpret(String context);
    }

    // Terminal expressions
    public static class TerminalExpression implements Expression {
        private String data;

        public TerminalExpression(String data) {
            this.data = data;
        }

        @Override
        public boolean interpret(String context) {
            return context.contains(data);
        }
    }

    // Non-terminal expression
    public static class OrExpression implements Expression {
        private Expression expr1;
        private Expression expr2;

        public OrExpression(Expression expr1, Expression expr2) {
            this.expr1 = expr1;
            this.expr2 = expr2;
        }

        @Override
        public boolean interpret(String context) {
            return expr1.interpret(context) || expr2.interpret(context);
        }
    }

}
