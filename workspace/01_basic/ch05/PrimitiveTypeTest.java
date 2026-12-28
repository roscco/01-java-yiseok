package ch05;

public class PrimitiveTypeTest {
    public static void main(String[] args) {    // main 메서드 : 자바 프로그램의 시작점
        // 주석 > 소스코드가 아닌 설명하는 문장임을 나타냄
        int age;   // 1. 변수 선언
        age = 25;   // 2. 변수에 값 할당
        System.out.println(age);    // 콘솔에 age 값을 출력하고 줄바꿈
        age = 30;   // 변수에 값을 재할당
        System.out.println(age);    // 하이브리드 언어기 때문에 출력 가능(컴파일 언어는 불가능)

        int score = 100;    // 변수 선언과 동시에 값을 할당
        System.out.println(score);

        byte b = 127;
        System.out.println(b);

        short s = 10000;
        System.out.println(s);

        int num = 100000000;
        System.out.println(num);

        long bignum = 10000000000L;
        System.out.println(bignum);

        double pi = 3.1415926535;
        System.out.println(pi);
        // 반지름이 5인 원의 넓이를 계산해서 출력
        System.out.println(pi * 5 * 5);
        // 반지름이 4인 원의 넓이를 계산해서 출력
        System.out.println(pi * 4 * 4);

        float shortPi = 3.14F;  // 플롯임을 명시하기 위해 F를 붙임, 대소문자 상관x 구별을 위해 대문자 권장
        System.out.println(shortPi);

        boolean isGood = true;
        System.out.println(isGood);

        boolean isMan = false;
        System.out.println(isMan);

        char grade = 'A';   // char 타입은 글자 하나만 쓰고 작은 따옴표로 지정(')
        System.out.println(grade);

        // 문자열(String) : 두 글자 이상의 문자열을 저장, 큰 따옴표로 지정(")
        String firstName = "멋쟁이";
        String lastName = "사자처럼";
        System.out.println(firstName);
        System.out.println(lastName);
        System.out.println(firstName + " " + lastName); // +로 문자열도 붙일 수 있음, " "처럼 공백 문자열 가능

        // final > 상수 선언, 통상적으로 모든 글자를 대문자로 선언
        final double PI = 3.1415926535; // JAVA는 소문자, 대문자를 구분함(SQL과 달리)
        System.out.println(PI * 5 * 5); // 반지름이 5인 원의 넓이 계산
        // PI = 3.14; // 상수는 변수와 달리 재할당이 불가
        System.out.println(PI * 4 * 4); // 반지름이 4인 원의 넓이 계산
    }
}
