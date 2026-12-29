package ch07;

// Switch문으로 작성
public class SwitchQuiz {
    public static void main(String[] args) {
        String result = "";

        // role이 ADMIN일 경우 "관리자 권한" 출력, USER일 경우 "일반 사용자" 출력, 둘 다 아닐 경우 "권한 없음" 출력
        String role = "ADMIN"; //   "ADMIN" 또는 "USER"

        // SUN, SAT 일 경우 "주말" 출력, MON, TUE, WED, THU, FRI 일 경우 "평일" 출력, 외엔 "알 수 없음" 출력
        String day = "SUN"; // SUN, MON, TUE, WED, THU, FRI, SAT

        // 1 이면 "하나", 2 이면 "둘", 나머지는 "기타"
        int num = 2;

        System.out.println(result);
    }
}
