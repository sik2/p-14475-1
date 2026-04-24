package com.ll;

public class Calc {

    public static int run(String expr) {
        expr = expr.trim();

        if (isWrappedByParentheses(expr)) {
            return run(expr.substring(1, expr.length() - 1));
        }

        int idx = findOperator(expr, '+');
        if (idx != -1) return add(expr, idx);

        idx = findOperator(expr, '-');
        if (idx != -1) return subtract(expr, idx);

        idx = findOperator(expr, '*');
        if (idx != -1) return multiply(expr, idx);

        if (expr.startsWith("-")) {
            return -run(expr.substring(1));
        }

        return Integer.parseInt(expr);
    }

    private static int add(String expr, int idx) {
        return run(expr.substring(0, idx)) + run(expr.substring(idx + 1));
    }

    private static int subtract(String expr, int idx) {
        return run(expr.substring(0, idx)) - run(expr.substring(idx + 1));
    }

    private static int multiply(String expr, int idx) {
        return run(expr.substring(0, idx)) * run(expr.substring(idx + 1));
    }

    private static boolean isWrappedByParentheses(String expr) {
        if (!expr.startsWith("(") || !expr.endsWith(")")) return false;

        int depth = 0;

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            if (c == '(') depth++;
            else if (c == ')') depth--;

            if (depth == 0 && i < expr.length() - 1) {
                return false;
            }
        }

        return depth == 0;
    }

    private static int findOperator(String expr, char op) {
        int depth = 0;

        for (int i = expr.length() - 1; i >= 0; i--) {
            char c = expr.charAt(i);

            if (c == ')') depth++;
            else if (c == '(') depth--;

            if (depth == 0 && c == op) {
                if (op == '-' && isUnaryMinus(expr, i)) {
                    continue;
                }

                return i;
            }
        }

        return -1;
    }

    private static boolean isUnaryMinus(String expr, int i) {
        int prevIndex = i - 1;

        while (prevIndex >= 0 && expr.charAt(prevIndex) == ' ') {
            prevIndex--;
        }

        if (prevIndex < 0) return true;

        char prev = expr.charAt(prevIndex);

        return prev == '+' || prev == '-' || prev == '*' || prev == '(';
    }
}