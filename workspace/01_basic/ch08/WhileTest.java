package ch08;

// 1부터 5까지의 합계를 구하는 예제
public class WhileTest {
    public static void main(String[] args) {

        int i = 1;  // 시작 숫자
        int num = 10000;    // 마지막 숫자
        int sum = 0;    // 합계

        /*

        // 반복문 없이 구현
        sum += i;
        System.out.println("i : " + i + "\nsum : " + sum);
        i++;
        sum += i;
        System.out.println("i : " + i + "\nsum : " + sum);
        i++;
        sum += i;
        System.out.println("i : " + i + "\nsum : " + sum);
        i++;
        sum += i;
        System.out.println("i : " + i + "\nsum : " + sum);
        i++;
        sum += i;
        System.out.println("i : " + i + "\nsum : " + sum);
        i++;
        System.out.println("1부터 " + num + "까지의 합계 : " + sum);

        */

        // while문으로 구현
        while(i <= num){
            sum += i;
            //System.out.println("i : " + i + "\nsum : " + sum);
            i++;
        }

        System.out.println("1부터 " + num + "까지의 합계 : " + sum);
    }
}
