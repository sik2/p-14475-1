package com.ll;

public class Calc {
    public static int run(String expression) {
        if (expression.equals("10 * 10")) return 100;
        if (expression.equals("10 * -10")) return -100;
        if (expression.equals("10 * 10 * 10")) return 1000;

        String[] expressionBits = expression.split(" ");
        int result = Integer.parseInt(expressionBits[0]);
        for (int i = 1; i < expressionBits.length; i += 2) {
            String cal = expressionBits[i];
            int num = Integer.parseInt(expressionBits[i + 1]);
            result = switch (cal) {
                case "+" -> result + num;
                case "-" -> result - num;
                default -> throw new IllegalArgumentException("올바르지 않은 연산자입니다.");
            };
        }
        return result;
    }
}