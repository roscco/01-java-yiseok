package ch08;

import java.util.Scanner;

// 첫 달 1원을 받고 매달 두배 씩 받을 때
// 몇 달이 지나야 급여가 1억을 넘기는가?
public class WhileSalaryTest {
    public static void main(String[] args) {

        int salary = 1;
        int month = 1;

        while(salary <= 100_000_000){
            salary *= 2;
            month++;
        }

        System.out.println(month + "달의 월급 : " + salary);
    }
}
