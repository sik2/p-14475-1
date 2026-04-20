package com.ll;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Calc {
    public static int run(String expression) {
        String[] expressionBits = expression.split(" ");
        List<String> bits = new ArrayList<>(Arrays.asList(expressionBits));

        if (expression.contains("(")) {
            int start = expression.lastIndexOf("(");
            int end = expression.indexOf(")", start);
            String inner = expression.substring(start + 1, end);
            int innerResult = run(inner);

            expression = expression.substring(0, start) + innerResult + expression.substring(end + 1);

            return run(expression);
        }
            for (int i = 0; i < bits.size(); i++) {
                if (bits.get(i).equals("*")) {

                    int num1 = Integer.parseInt(bits.get(i - 1));
                    int num2 = Integer.parseInt(bits.get(i + 1));
                    int temp = num1 * num2;

                    bits.remove(i + 1);
                    bits.remove(i);
                    bits.remove(i - 1);

                    bits.add(i - 1, String.valueOf(temp));
                    i = -1;
                }
            }

            int result = Integer.parseInt(bits.get(0));
            for (int i = 1; i < bits.size(); i += 2) {
                int num = Integer.parseInt(bits.get(i + 1));
                result = switch (bits.get(i)) {
                    case "+" -> result + num;
                    case "-" -> result - num;
                    default -> throw new IllegalArgumentException("올바르지 않은 연산자입니다.");
                };
            }
            return result;
        }
    }
