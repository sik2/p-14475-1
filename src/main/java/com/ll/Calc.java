package com.ll;

public class Calc {
    public static int run(String expr) {
        if (expr.contains("+")) {
            String[] parts = expr.split(" \\+ ");
            return Integer.parseInt(parts[0]) + Integer.parseInt(parts[1]);
        }

        if (expr.contains("-")) {
            String[] parts = expr.split(" - ");
            return Integer.parseInt(parts[0]) - Integer.parseInt(parts[1]);
        }

        return 0;
    }
}