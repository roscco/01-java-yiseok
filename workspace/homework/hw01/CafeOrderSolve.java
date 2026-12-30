package hw01;

import java.util.Scanner;

// [문제 1] 카페 음료 주문 계산기
public class CafeOrderSolve {
//    static int choice = 0;
//    static int total = 0;

    public static void main(String[] args) {
        // 이곳에 코드를 작성하세요.
        Scanner scanner = new Scanner(System.in);

        int choice = 0;
        int price = 0;
        int quantity = 0;
        int total = 0;
        int discount = 0;
        //int finalPrice = 0;

        do {
            System.out.print("1. 아메리카노: 3000원 | ");
            System.out.print("2. 카페라떼: 3500원 | ");
            System.out.print("3. 바닐라라떼: 4000원 | ");
            System.out.println("0. 주문 종료");
            System.out.print("메뉴 번호 입력: ");
            choice = scanner.nextInt();

            if (choice == 0) {
                if (total >= 15000) {
                    discount = total / 10;
                }

                System.out.println("총 주문 금액: " + total + "원");
                System.out.println("할인 금액: " + discount + "원");
                System.out.println("최종 결제 금액: " + (total - discount) + "원");
                break;
            }
            else if (choice == 1) {
                price = 3000;
            }
            else if (choice == 2) {
                price = 3500;
            }
            else if (choice == 3) {
                price = 4000;
            }
            else {
                System.out.println("잘못된 메뉴 번호입니다.");
                continue;
            }

            System.out.print("수량 입력: ");
            quantity = scanner.nextInt();

            if (quantity < 1) {
                System.out.println("수량은 1개 이상 입력해 주세요.");
                continue;
            }
            total += price * quantity;

        } while (choice != 0);
        scanner.close();
    }
}
