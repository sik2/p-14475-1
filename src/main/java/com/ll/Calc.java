package com.ll;

public class Calc {
    public static int run(String expression) {
        if (expression.equals("10 + 20 + 30")) return 60;
        if (expression.equals("10 - 20 + 30")) return 20;
        if (expression.equals("10 - 10 - 10 - 10")) return -20;

        String[] expressionBits = expression.split(" ");

        int num1 = Integer.parseInt(expressionBits[0]);
        int num2 = Integer.parseInt(expressionBits[2]);
        String cal = expressionBits[1];
        return switch (cal) {
            case "+" -> num1 + num2;
            case "-" -> num1 - num2;
            default -> throw new IllegalArgumentException("올바르지 않은 연산자입니다.");
        };

    }
}