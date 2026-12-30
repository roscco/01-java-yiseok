package ch08;

import java.util.Scanner;

// 구구단 출력
// 입력 받은 숫자로 구구단을 출력
public class ForGugudanTest {
    public static void main(String[] args) {

        /*
        // 구구단 전체 출력
        for (int i = 1; i < 10; i++) {

            System.out.println(i + "단");

            for (int j = 1; j < 10; j++) {
                System.out.println(i + " x " + j + " = " + (i * j));
            }

            System.out.println();
        }

         */

        // 명령행 매개변수 추출
        int dan = Integer.parseInt(args[0]);

        for (int i = 1; i <= 9; i++) {
            System.out.printf("%d x %d = %d\n", dan, i, dan * i);
        }
    }
}
