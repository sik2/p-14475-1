package com.ll;

public class Calc {

    public static int run(String expr) {
        expr = expr.trim();

        // 단항 마이너스 처리
        if (expr.startsWith("-")) {
            return -run(expr.substring(1));
        }

        // 전체 괄호 제거
        if (expr.startsWith("(") && expr.endsWith(")")) {
            return run(expr.substring(1, expr.length() - 1));
        }

        int idx = findOperator(expr, '+');
        if (idx != -1) {
            return run(expr.substring(0, idx)) + run(expr.substring(idx + 1));
        }

        idx = findOperator(expr, '-');
        if (idx != -1) {
            return run(expr.substring(0, idx)) - run(expr.substring(idx + 1));
        }

        idx = findOperator(expr, '*');
        if (idx != -1) {
            return run(expr.substring(0, idx)) * run(expr.substring(idx + 1));
        }

        return Integer.parseInt(expr);
    }

    private static int findOperator(String expr, char op) {
        int depth = 0;

        for (int i = expr.length() - 1; i >= 0; i--) {
            char c = expr.charAt(i);

            if (c == ')') depth++;
            else if (c == '(') depth--;

            // 괄호 밖에서만 연산자 찾기
            if (depth == 0 && c == op) {

                // 단항 마이너스 처리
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

        // 공백 스킵
        while (prevIndex >= 0 && expr.charAt(prevIndex) == ' ') {
            prevIndex--;
        }

        // 맨 앞이면 단항
        if (prevIndex < 0) return true;

        char prev = expr.charAt(prevIndex);

        // 연산자 뒤면 단항
        return prev == '+' || prev == '-' || prev == '*' || prev == '(';
    }
}