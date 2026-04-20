package com.ll;

public class Calc {
    public static int run(String expression) {
        while (expression.contains("(")) {
            int start = expression.lastIndexOf("(");
            int end = expression.indexOf(")", start);

            String inner = expression.substring(start + 1, end);
            int innerResult = run(inner);

            expression = expression.substring(0, start) + innerResult + expression.substring(end + 1);
        }

        String[] expressionBits = expression.split(" ");

        for ( int i = 1; i < expressionBits.length; i += 2) {
            String operator = expressionBits[i];

            if(operator.equals("*")) {
                expressionBits[i + 1] = String.valueOf(Integer.parseInt(expressionBits[i - 1]) * Integer.parseInt(expressionBits[i + 1]) );
                expressionBits[i - 1] = "0";
                expressionBits[i] = "+";
            }
        }
        int result = Integer.parseInt(expressionBits[0]);

        for (int i = 1; i < expressionBits.length; i += 2) {
            String operator = expressionBits[i];

            int num = Integer.parseInt(expressionBits[i + 1]);

            if(operator.equals("+")) {
                result += num;
            } else if(operator.equals("-")) {
                result -= num;
            }
        }

        return result;
    }

}
