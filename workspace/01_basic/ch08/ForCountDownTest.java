package ch08;

// 10부터 1까지 카운트 다운
public class ForCountDownTest {
    public static void main(String[] args) throws InterruptedException {

        for (int i = 10; i > 0; i--) {
            System.out.println("카운트 다운 " + i);
            Thread.sleep(1000);
        }

        System.out.println("2027년이 밝았습니다. HAPPY NEW YEAR!");
    }
}
