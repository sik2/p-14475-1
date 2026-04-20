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

        int lastMul = expression.lastIndexOf(" * ");
        int lastDiv = expression.lastIndexOf(" / ");
        int index = Math.max(lastMul, lastDiv); // 둘 중 더 오른쪽에 있는 연산자를 선택 -> 앞의껄 먼저 처리해야하기에

        if (index != -1) {
            String left = expression.substring(0, index);
            String right = expression.substring(index + 3);
            String operator = expression.substring(index + 1, index + 2); // 어떤 연산자인지 확인

            if (operator.equals("*")) {
                return run(left) * run(right);
            } else {
                return run(left) / run(right);
            }
        }

        return Integer.parseInt(expression.replace(" ", ""));
    }

}