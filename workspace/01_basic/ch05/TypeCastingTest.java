package ch05;

public class TypeCastingTest
{
    public static void main(String[] args)
    {
        int a = 2100000000;
        // double b = (double)a;   // 굳이 괄호를 써서 명시적 형변환 필요 없음(작 > 큰 이라)
        double b = a;
        System.out.println(b);

        double pi = 3.14;
        // int p = pi; // 큰 > 작이라 명시적 형변환 반드시 필요
        int p = (int)pi;    // 형변환이 되며 소수점 뒤가 버려짐
        System.out.println(pi + " -> " + p);  // 3.14가 아닌 3이 출력


    }
}
