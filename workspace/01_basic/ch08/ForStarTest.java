package ch08;

import java.util.List;
import java.util.function.IntConsumer;

public class ForStarTest {
    public static void main(String[] args) {
        int n = 10;

        List.<IntConsumer>of(
                ForStarTest::star1,
                ForStarTest::star2,
                ForStarTest::star3,
                ForStarTest::star4,
                ForStarTest::star5,
                ForStarTest::star6,
                ForStarTest::star7
        )
                .forEach(shape -> {
                    shape.accept(n);
                    System.out.println();
                });
    }

    static void star1(int n) {
        // *****
        // *****
        // *****
        // *****
        // *****
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void star2(int n) {
        // *
        // **
        // ***
        // ****
        // *****
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void star3(int n) {
        // *****
        // ****
        // ***
        // **
        // *
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void star4(int n) {
        //     *
        //    **
        //   ***
        //  ****
        // *****
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                System.out.print(" ");
            }

            for (int j = 0; j < i + 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void star5(int n) {
        // *****
        //  ****
        //   ***
        //    **
        //     *
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }

            for (int j = 0; j < n - i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    static void star6(int n) {
        if (n % 2 == 0) n++;
        int mid = n / 2;
        for (int i = 0; i < n; i++) {
            int dist = Math.abs(i - mid);

            for (int j = 0; j < mid - dist; j++) {
                System.out.print(" ");
            }

            for (int j = 0; j < 2 * dist + 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void star7(int n) {
        //     *
        //    ***
        //   *****
        //  *******
        // *********
        if (n % 2 == 0) n++;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < 2 * i + 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
