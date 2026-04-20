package com.ll;

import java.util.Scanner;

public class App {
    public void run() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("계산식을 입력해 주세요. (종료: q): ");
            String expression = scanner.nextLine();
            if (expression.equals("q")) break;
            try {
                System.out.println("계산식 결과: " + Calc.run(expression));
            } catch (IllegalArgumentException e) {
                System.out.println("오류: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
