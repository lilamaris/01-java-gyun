package ch05;

public class TypeCastingTest {
    public static void main(String[] args) {
        int a = 2100000000;

        // 명시적 형변환이 필요없다
        // double b = (double)a;
        double b = a;

        System.out.println(a + " -> " + b);

        double pi = 3.14;
        // 명시적 형변환이 필요하다.
        int p = (int) pi;

        System.out.println(pi + " -> " + p);
    }
}
