package com.ll;

public class Calc {
    public static int run(String expression) {
        if (expression.contains(" + ")) {
            String[] expressionBits = expression.split(" \\+ ");
            return Integer.parseInt(expressionBits[0]) + Integer.parseInt(expressionBits[1]);
        } else if (expression.contains(" - ")) {
            String[] expressionBits = expression.split(" - ");
            return Integer.parseInt(expressionBits[0]) - Integer.parseInt(expressionBits[1]);
        }

        return Integer.parseInt(expression);
    }

}
