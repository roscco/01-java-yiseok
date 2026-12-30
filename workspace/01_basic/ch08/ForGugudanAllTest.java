package ch08;

// 2~9단 출력
public class ForGugudanAllTest {
    public static void main(String[] args) {
        gugudan();
        gugudan2();
    }

    // 전체 출력
    static void gugudan(){
        for (int i = 1; i < 10; i++) {

            System.out.println(i + "단");

            for (int j = 1; j < 10; j++) {
                System.out.println(i + " x " + j + " = " + (i * j));
            }

            System.out.println();
        }
    }

    // 2~9단 출력
    static void gugudan2(){
        for (int i = 1; i < 10; i++) {
            for (int j = 2; j < 10; j++) {
                System.out.print(j + " x " + i + " = " + (j * i) + "\t");
            }

            System.out.println();
        }
    }
}
