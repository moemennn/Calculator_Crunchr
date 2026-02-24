package edu.fandm.mibrahi1.calculator;

public class Entry {

    private final String expression;
    private final double result;

    public Entry(String expression, double result) {
        this.expression = expression;
        this.result = result;
    }

    public String getExpression() {
        return expression;
    }

    public double getResult() {
        return result;
    }

    @Override
    public String toString() {
        return expression + " = " + result;
    }
}
