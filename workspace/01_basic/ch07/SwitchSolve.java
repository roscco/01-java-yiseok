package ch07;

// Switch문으로 작성
public class SwitchSolve {
    public static void main(String[] args) {
        String result = "";

        // role이 ADMIN일 경우 "관리자 권한" 출력, USER일 경우 "일반 사용자" 출력, 둘 다 아닐 경우 "권한 없음" 출력
        String role = "USER"; //   "ADMIN" 또는 "USER"

        switch (role) {
            case "ADMIN":
                result += "관리자 권한\n";
                break;
            case "USER":
                result += "일반 사용자\n";
                break;
            default:
                result += "권한 없음\n";
                break;
        }

        // Switch Expression으로 구현
        switch (role) {
            case "ADMIN" -> System.out.println("관리자 권한");
            case "USER" -> System.out.println("일반 사용자");
            default -> System.out.println("권한 없음");
        }

        // SUN, SAT 일 경우 "주말" 출력, MON, TUE, WED, THU, FRI 일 경우 "평일" 출력, 외엔 "알 수 없음" 출력
        String day = "TUE"; // SUN, MON, TUE, WED, THU, FRI, SAT

        switch (day) {
            case "SUN":
            case "SAT":
                result += "주말\n";
                break;
            case "MON":
            case "TUE":
            case "WED":
            case "THU":
            case "FRI":
                result += "평일\n";
                break;
            default:
                result += "알 수 없음\n";
                break;
        }

        // Switch Expression으로 구현
        switch (day) {
            case "SUN", "SAT" -> System.out.println("주말");
            case "MON", "TUE", "WED", "THU", "FRI" -> System.out.println("평일");
            default -> System.out.println("알 수 없음");
        }

        // 1 이면 "하나", 2 이면 "둘", 나머지는 "기타"
        int num = 2;

        switch (num) {
            case 1:
                result += "하나\n";
                break;
            case 2:
                result += "둘\n";
                break;
            default:
                result += "기타\n";
                break;
        }

        // Switch Expression으로 구현
        String result2 = switch (num) {
            case 1 -> "하나";
            case 2 -> "둘";
            default -> "기타";
        };

        System.out.println(result2);
        System.out.println(result);
    }
}
