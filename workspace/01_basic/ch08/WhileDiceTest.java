package ch08;

// 6이 나올 때까지 주사위를 던져보자!
public class WhileDiceTest {
    public static void main(String[] args) {
        int num = 0;    // 주사위 숫자
        int count = 0;  // 던진 횟수
        int target = 6; // 목표 주사위

        while (num != target){   // 주사위 숫자가 6이 될 때까지
            // 주사위 던지기
            num = 1 + (int)(Math.random() * 6);
            count++;
        }

        System.out.println(count + "회 던져 " + target + "이 나왔습니다!");
    }
}
