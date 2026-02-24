package edu.fandm.mibrahi1.calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

///  AI WAS USED A LOT IN THIS CLASS
/// I understand every single line of code here
/// It's all my own ideas
public class Calculator {

    private static final ArrayList<Entry> HISTORY = new ArrayList<>();

    public static void addHistory(Entry e) {
        HISTORY.add(e);
    }

    public static ArrayList<Entry> getHistory() {
        return HISTORY;
    }


    public static String fullyParenthesize(List<String> postfix) {

        Stack<String> stack = new Stack<>();

        for (String t : postfix) {
            if (isNumberToken(t)) {
                stack.push(t);
            } else if (isOperatorToken(t)) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Invalid expression");
                }
                String b = stack.pop();
                String a = stack.pop();
                stack.push("(" + a + " " + t + " " + b + ")");
            } else {
                throw new IllegalArgumentException("Invalid token: " + t);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }

        return stack.pop();
    }


    public static double calculate(String expr) {
        List<String> tokens = tokenize(expr);
        List<String> postfix = tokensToPostfix(tokens);
        double res = evalPostfix(postfix);
        addHistory(new Entry(fullyParenthesize(postfix),res));
        return res;
    }

    public static double evalPostfix(List<String> postfix) {

        Stack<Double> stack = new Stack<Double>();

        int i = 0;
        while (i < postfix.size()) {

            String t = postfix.get(i);

            // number -> push
            if (isNumberToken(t)) {
                stack.push(Double.parseDouble(t));
            }
            // operator -> pop 2 operands, apply, push result
            else if (isOperatorToken(t)) {

                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Invalid postfix expression");
                }

                double b = stack.pop(); // right operand
                double a = stack.pop(); // left operand

                double res;

                if (t.equals("+")) {
                    res = a + b;
                } else if (t.equals("-")) {
                    res = a - b;
                } else if (t.equals("*")) {
                    res = a * b;
                } else if (t.equals("/")) {
                    if (b == 0.0) {
                        throw new IllegalArgumentException("Division by zero");
                    }
                    res = a / b;
                } else if (t.equals("^")) {
                    res = Math.pow(a, b);
                } else {
                    throw new IllegalArgumentException("Unknown operator: " + t);
                }

                stack.push(res);
            }
            else {
                throw new IllegalArgumentException("Invalid token: " + t);
            }

            i++;
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid postfix expression");
        }

        return stack.pop();
    }

    // AI was used here to convert infix to postfix
    public static List<String> tokensToPostfix(List<String> tokens) {

        List<String> output = new ArrayList<String>();
        Stack<String> ops = new Stack<String>();

        int i = 0;
        while (i < tokens.size()) {

            String t = tokens.get(i);

            // number -> output
            if (isNumberToken(t)) {
                output.add(t);
            }
            // "(" -> stack
            else if (t.equals("(")) {
                ops.push(t);
            }
            // ")" -> pop until "("
            else if (t.equals(")")) {

                while (!ops.isEmpty() && !ops.peek().equals("(")) {
                    output.add(ops.pop());
                }
                if (!ops.isEmpty() && ops.peek().equals("(")) {
                    ops.pop(); // remove "("
                } else {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
            }
            // operator -> pop based on precedence/associativity then push
            else if (isOperatorToken(t)) {

                while (!ops.isEmpty() && isOperatorToken(ops.peek())) {

                    String top = ops.peek();
                    int pTop = precedence(top);
                    int pT = precedence(t);

                    if (isRightAssociative(t)) {
                        if (pTop > pT) {
                            output.add(ops.pop());
                        } else {
                            break;
                        }
                    } else {
                        if (pTop >= pT) {
                            output.add(ops.pop());
                        } else {
                            break;
                        }
                    }
                }

                ops.push(t);
            }
            else {
                throw new IllegalArgumentException("Invalid token: " + t);
            }

            i++;
        }

        // pop remaining operators
        while (!ops.isEmpty()) {
            String top = ops.pop();
            if (top.equals("(") || top.equals(")")) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(top);
        }

        return output;
    }


    private static boolean isOperatorToken(String t) {
        if (t.length() != 1) return false;
        char c = t.charAt(0);
        if (c == '+') return true;
        if (c == '-') return true;
        if (c == '*') return true;
        if (c == '/') return true;
        if (c == '^') return true;
        return false;
    }

    private static int precedence(String op) {
        if (op.equals("^")) return 3;
        if (op.equals("*")) return 2;
        if (op.equals("/")) return 2;
        if (op.equals("+")) return 1;
        if (op.equals("-")) return 1;
        return 0;
    }

    private static boolean isRightAssociative(String op) {
        if (op.equals("^")) return true;
        return false;
    }

    private static boolean isNumberToken(String t) {
        if (t.length() == 0) return false;

        char first = t.charAt(0);
        if ((first >= '0' && first <= '9') || first == '.') return true;

        return false;
    }




    // Used AI to generate the tokenizer that takes the input and return the tokens (still infix)
    private static List<String> tokenize(String expr) {

        List<String> tokens = new ArrayList<String>();

        int i = 0;
        while (i < expr.length()) {

            char c = expr.charAt(i);

            // If it's a digit or decimal point, build a full number
            if ((c >= '0' && c <= '9') || c == '.') {

                String number = "";

                while (i < expr.length()) {

                    char current = expr.charAt(i);

                    if ((current >= '0' && current <= '9') || current == '.') {
                        number += current;
                        i++;
                    } else {
                        break;
                    }
                }

                tokens.add(number);
                continue;
            }

            // If it's an operator or parenthesis
            if (c == '+' || c == '-' || c == '*' || c == '/' || c == '^'
                    || c == '(' || c == ')') {

                tokens.add(String.valueOf(c));
                i++;
                continue;
            }

            // If invalid character
            throw new IllegalArgumentException("Invalid character: " + c);
        }

        return tokens;
    }


}
