package com.ll;

public class Calc {

    public static int run(String expression) {

        expression = expression.trim();

        if (expression.isEmpty()) {
            return 0;
        }

        if (expression.contains("(")) {

            while (expression.contains("(")) {
                int lastOpen = expression.lastIndexOf("(");
                int firstClose = expression.indexOf(")", lastOpen);

                String innerExpr = expression.substring(lastOpen + 1, firstClose);

                int result = run(innerExpr);

                expression = expression.substring(0, lastOpen) + result + expression.substring(firstClose + 1);
            }

            return run(expression);
        }

        if (expression.contains(" + ")) {
            String[] bits = expression.split(" \\+ ", 2);

            return run(bits[0]) + run(bits[1]);
        }

        if (expression.contains(" - ")) {
            int index = expression.lastIndexOf(" - ");
            String left = expression.substring(0, index);
            String right = expression.substring(index + 3);

            return run(left) - run(right);
        }

        if (expression.contains(" * ")) {
            String[] bits = expression.split(" \\* ", 2);

            return run(bits[0]) * run(bits[1]);
        }

        if (expression.contains(" / ")) {
            int index = expression.lastIndexOf(" / ");
            String left = expression.substring(0, index);
            String right = expression.substring(index + 3);

            return run(left) / run(right);
        }

        return Integer.parseInt(expression.replace(" ", ""));
    }

}