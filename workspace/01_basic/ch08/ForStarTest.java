package ch08;

public class ForStarTest {
    public static void main(String[] args) {
        star1();
        star2();
        star3();
        star4();
        star5();
    }

    // 별 쌓기 사각형
    static void star1() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();
    }

    // 별 쌓기 삼각형(하드코딩)
    static  void star2() {

        for (int i = 1; i <= 1; i++) {
            System.out.print("*");
        }
        System.out.println();

        for (int i = 1; i <= 2; i++) {
            System.out.print("*");
        }
        System.out.println();

        for (int i = 1; i <= 3; i++) {
            System.out.print("*");
        }
        System.out.println();

        for (int i = 1; i <= 4; i++) {
            System.out.print("*");
        }
        System.out.println();

        for (int i = 1; i <= 5; i++) {
            System.out.print("*");
        }
        System.out.println();

        System.out.println();
    }

    // 별 쌓기 삼각형
    static void star3() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();
    }

    // 별 쌓기 역삼각형
    static void star4() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 6 - i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();
    }

    // 별 쌓기 좌우 반전
    static void star5() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();
    }
}
