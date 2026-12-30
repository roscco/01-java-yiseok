package hw01;

import java.util.Scanner;

// [문제 3] 피라미드 별 찍기
public class StarPyramidSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 이곳에 코드를 작성하세요.
        boolean correct = true;

        do {
            System.out.print("피라미드 층수 입력 (1~10): ");
            int n = scanner.nextInt();

            if (n < 1 || n > 10) {
                System.out.println("1~10 사이의 숫자를 입력해 주세요.");
                correct = false;
            }
            else {
                for (int i = 1; i <= n; i++) {
                    for (int k = 1; k <= n - i; k++) {
                        System.out.print(" ");
                    }
                    for (int j = 1; j <= i * 2 - 1; j++) {
                        System.out.print("*");
                    }
                    System.out.println();
                }
                correct = true;
            }
        }while (correct == false);

        scanner.close();
    }
}
