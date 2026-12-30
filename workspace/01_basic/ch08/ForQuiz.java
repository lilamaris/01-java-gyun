package ch08;

public class ForQuiz {
    public static void main(String[] args) {
        int total = 0, odd = 0, even = 0;

        // 1~100 합계
        for (int i = 1; i <= 100; i++) total += i;
        System.out.println("1~100 합계: " + total);

        // 1~100 홀수 합계
        for (int i = 1; i <= 100; i += 2) odd += i;
        System.out.println("1~100 홀수: " + odd);

        // 1~100 짝수 합계
        for (int i = 2; i <= 100; i += 2) even += i;
        System.out.println("1~100 짝수: " + even);

//        int n = 100;
//        int h = n / 2;
//
//        int total = n * (n + 1) / 2;
//        int odd   = h * h;
//        int even  = h * (h + 1);
//
//        System.out.printf("1~100 합계:   %,5d%n", total);
//        System.out.printf("1~100 홀수:   %,5d%n", odd);
//        System.out.printf("1~100 짝수:   %,5d%n", even);
    }
}