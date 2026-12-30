package ch08;

public class ForBreakContinueTest {
    public static void main(String[] args) {

        // 1~100 홀수 합계 continue 이용
        int sum1 = 0;

        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                continue;
            }
            else  {
                sum1 += i;
            }
        }
        System.out.println("1~100 홀수 합계 : " + sum1);

        // 1~100 합계 break 이용
        int sum2 = 0;
        int num = 1;

        while (true) {
            sum2 += num;
            num++;

            if (num > 100) break;
        }
        System.out.println("1~100 합계 : " + sum2);

    }
}
