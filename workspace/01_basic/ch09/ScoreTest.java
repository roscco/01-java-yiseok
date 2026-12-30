package ch09;

// 국어, 영어, 수학, 점수를 이용해서 총점과 평균을 계산하시오
public class ScoreTest {
    public static void main(String[] args) {
        // 하루의 성적
        int haruKor = 100; // 국어
        int haruEng = 90;  // 영어
        int haruMath = 85; // 수학

        // 나무의 성적
        int namuKor = 90; // 국어
        int namuEng = 80;  // 영어
        int namuMath = 75; // 수학

        // 각 학생의 총점과 평균 출력
        int haruSum = haruKor + haruEng + haruMath; // 하루의 총점
        double haruAvg = haruSum / 3.0; // 하루의 평균
//        haruAvg = Math.round(haruAvg);  // 소수점 첫째 자리 반올림
        haruAvg = Math.round(haruAvg * 10) / 10.0;  // 소수점 둘째 자리 반올림
        System.out.println("하루의 총점 : " + haruSum);
        System.out.println("하루의 평균 : " + haruAvg);

        int namuSum = namuKor + namuEng + namuMath; // 나무의 총점
        double namuAvg = namuSum / 3.0; // 나무의 평균
        namuAvg = Math.round(namuAvg);
        System.out.println("나무의 총점 : " + namuSum);
        System.out.println("나무의 평균 : " + namuAvg);

        // 반 총점과 평균 출력
        int totalSum = haruSum + namuSum;   // 전체 총점
        double totalAvg = Math.round(totalSum / (3 * 2.0));   // 전체 평균
        System.out.println("전체 총점 : " + totalSum);
        System.out.println("전체 평균 : " + totalAvg);
    }
}
