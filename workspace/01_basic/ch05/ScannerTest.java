package ch05;

import java.util.Scanner;

public class ScannerTest
{
    public static void main(String[] args)
    {
        Scanner scanner =  new Scanner(System.in);

        System.out.print("이름 입력 : ");   // print문자열 출력(줄바꿈x)
        String name = scanner.nextLine();   // 입력 받을 형식 지정

        System.out.print("나이 입력 : ");
        int age = scanner.nextInt();    // 입력 받을 형식 지정

        System.out.print("키 입력 : ");
        double height = scanner.nextDouble();   // 입력 받을 형식 지정

        System.out.printf("입력 결과 - 이름 : %s, 나이 : %d, 키 : %.1f", name, age, height);
        // printf문자열 출력(c언어 같은 형식)
    }
}
