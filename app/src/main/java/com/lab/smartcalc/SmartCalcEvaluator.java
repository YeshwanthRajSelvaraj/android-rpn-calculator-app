package com.lab.smartcalc;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;


public class SmartCalcEvaluator {
    private boolean isDegreesMode = true;

    public void setDegreesMode(boolean degreesMode) {
        this.isDegreesMode = degreesMode;
    }

    public boolean isDegreesMode() {
        return this.isDegreesMode;
    }

    public double evaluate(String expression) throws Exception {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("Empty expression");
        }
        String normalized = expression.replace("×", "*").replace("÷", "/").replace("√", "sqrt").replace("π", String.valueOf(3.141592653589793d)).replace(" ", "");
        List<String> tokens = tokenize(normalized);
        List<String> rpn = toRPN(tokens);
        return evaluateRPN(rpn);
    }

    private List<String> tokenize(String expr) throws Exception {
        List<String> tokens = new ArrayList<>();
        int len = expr.length();
        int i = 0;
        while (i < len) {
            char c = expr.charAt(i);
            if (Character.isDigit(c) || c == '.') {
                StringBuilder sb = new StringBuilder();
                while (i < len && (Character.isDigit(expr.charAt(i)) || expr.charAt(i) == '.')) {
                    sb.append(expr.charAt(i));
                    i++;
                }
                tokens.add(sb.toString());
            } else if (c == '-') {
                boolean isUnary = true;
                if (!tokens.isEmpty() && !isOperator(tokens.get(tokens.size() - 1)) && !tokens.get(tokens.size() - 1).equals("(") && !isFunction(tokens.get(tokens.size() - 1))) {
                    isUnary = false;
                }
                if (isUnary) {
                    tokens.add("NEG");
                } else {
                    tokens.add("-");
                }
                i++;
            } else if (c == '+' || c == '*' || c == '/' || c == '%' || c == '^' || c == '(' || c == ')') {
                tokens.add(String.valueOf(c));
                i++;
            } else if (c == 'e' && (i + 1 == len || !Character.isLetter(expr.charAt(i + 1)))) {
                tokens.add(String.valueOf(2.718281828459045d));
                i++;
            } else if (Character.isLetter(c)) {
                StringBuilder fn = new StringBuilder();
                while (i < len && Character.isLetter(expr.charAt(i))) {
                    fn.append(expr.charAt(i));
                    i++;
                }
                String fnName = fn.toString().toLowerCase();
                if (isFunction(fnName)) {
                    tokens.add(fnName);
                } else {
                    throw new IllegalArgumentException("Unknown symbol: " + fnName);
                }
            } else {
                throw new IllegalArgumentException("Unexpected character: " + c);
            }
        }
        return tokens;
    }

    private boolean isOperator(String t) {
        return t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/") || t.equals("%") || t.equals("^") || t.equals("NEG");
    }

    private boolean isFunction(String t) {
        return t.equals("sin") || t.equals("cos") || t.equals("tan") || t.equals("sqrt") || t.equals("ln") || t.equals("log");
    }

    
    
    private int precedence(String op) {
        switch (op) {
            case "NEG":
                return 4;
            case "^":
                return 3;
            case "*":
            case "/":
            case "%":
                return 2;
            case "+":
            case "-":
                return 1;
            default:
                return 0;
        }
    }

    private boolean isRightAssociative(String op) {
        return op.equals("^") || op.equals("NEG");
    }

    private List<String> toRPN(List<String> tokens) throws Exception {
        List<String> output = new ArrayList<>();
        Deque<String> stack = new ArrayDeque<>();
        for (String token : tokens) {
            if (isNumber(token)) {
                output.add(token);
            } else if (isFunction(token)) {
                stack.push(token);
            } else if (isOperator(token)) {
                while (!stack.isEmpty() && (isFunction(stack.peek()) || (isOperator(stack.peek()) && (precedence(stack.peek()) > precedence(token) || (precedence(stack.peek()) == precedence(token) && !isRightAssociative(token)))))) {
                    output.add(stack.pop());
                }
                stack.push(token);
            } else if (token.equals("(")) {
                stack.push(token);
            } else if (token.equals(")")) {
                boolean foundMatching = false;
                while (!stack.isEmpty()) {
                    String top = stack.pop();
                    if (top.equals("(")) {
                        foundMatching = true;
                        break;
                    }
                    output.add(top);
                }
                if (!foundMatching) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
                if (!stack.isEmpty() && isFunction(stack.peek())) {
                    output.add(stack.pop());
                }
            } else {
                continue;
            }
        }
        while (!stack.isEmpty()) {
            String top2 = stack.pop();
            if (top2.equals("(") || top2.equals(")")) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(top2);
        }
        return output;
    }

    private boolean isNumber(String token) {
        try { Double.parseDouble(token); return true; }
        catch (NumberFormatException e) { return false; }
    }

    private double evaluateRPN(List<String> rpn) {
        Deque<Double> stack = new ArrayDeque<>();
        for (String t : rpn) {
            if (isNumber(t)) { stack.push(Double.parseDouble(t)); continue; }
            if (stack.isEmpty()) throw new IllegalArgumentException("Missing value");
            double b = stack.pop();
            double angle = isDegreesMode ? Math.toRadians(b) : b;
            double value;
            switch (t) {
                case "NEG": value = -b; break;
                case "sin": value = Math.sin(angle); break;
                case "cos": value = Math.cos(angle); break;
                case "tan": value = Math.tan(angle); break;
                case "sqrt": value = Math.sqrt(b); break;
                case "ln": value = Math.log(b); break;
                case "log": value = Math.log10(b); break;
                default:
                    if (stack.isEmpty()) throw new IllegalArgumentException("Missing operand");
                    double a = stack.pop();
                    switch (t) {
                        case "+": value = a + b; break;
                        case "-": value = a - b; break;
                        case "*": value = a * b; break;
                        case "/": value = a / b; break;
                        case "%": value = a % b; break;
                        case "^": value = Math.pow(a, b); break;
                        default: throw new IllegalArgumentException("Unknown operator");
                    }
            }
            if (!Double.isFinite(value)) throw new ArithmeticException("Undefined result");
            stack.push(value);
        }
        if (stack.size() != 1) throw new IllegalArgumentException("Invalid expression");
        return stack.pop();
    }
}
