package ch06;

public class OperatorPriorityTest {
    public static void main(String[] args) {
        // 1. 산술 연산자 우선 순위 : 곱셈이 덧셈보다 우선
        int result1 = 5 + 3 * 2;    // 5 + 6 = 11
        System.out.println("result1 = " + result1);

        // 괄호 사용 시 우선순위 1순위가 됨
        int result2 = (5 + 3) * 2;  // 8 * 2 = 16
        System.out.println("result2 = " + result2);

        // 2. 비교 연산자와 논리 연산자의 우선 순위 : 비교 연산자가 우선
        boolean result3 = (10 > 5) && 3 < 1;  // true && false -> false
        System.out.println("result3 = " + result3);
    }
}
