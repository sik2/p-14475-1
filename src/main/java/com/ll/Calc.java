package com.ll;

public class Calc {
    public static int run(String expr) {
        expr = expr.trim();

        // + 먼저 처리
        if (expr.contains("+")) {
            int idx = expr.lastIndexOf("+");
            return run(expr.substring(0, idx)) + run(expr.substring(idx + 1));
        }

        // - 처리
        if (expr.contains("-")) {
            int idx = expr.lastIndexOf("-");
            return run(expr.substring(0, idx)) - run(expr.substring(idx + 1));
        }

        if (expr.contains("*")) {
            int idx = expr.lastIndexOf("*");
            return run(expr.substring(0, idx)) * run(expr.substring(idx + 1));
        }

        // 숫자
        return Integer.parseInt(expr.trim());
    }
}