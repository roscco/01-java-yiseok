package ch08;

// 첫 달 1원을 받고 매달 두배 씩 받을 때
// 3년 째 되는 달에는 얼마를 받는가?
public class ForSalaryTest {
    public static void main(String[] args) {

        /*
        // 값의 범위가 int형의 범위를 벗어나 오버플로우 발생
        int salary = 1; // 월급

        for(int month = 1;month < 36;month++) {
            salary *= 2;
            System.out.println("salary : " + salary);
        }

        System.out.println("3년 째 되는 달에 받는 금액은 " + salary + "원 입니다.");
         */

        long salary = 1; // 월급

        for(int month = 1;month < 36;month++) {
            System.out.println(month + "개월 차 급여 : " + salary);
            salary *= 2;
        }

        System.out.println("3년 째 되는 달에 받는 금액은 " + salary + "원 입니다.");
    }
}
