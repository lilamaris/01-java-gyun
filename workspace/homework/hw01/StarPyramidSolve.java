package hw01;

import java.util.Scanner;

// [문제 3] 피라미드 별 찍기
public class StarPyramidSolve {
    public static final int MIN_HEIGHT = 1;
    public static final int MAX_HEIGHT = 10;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int height = readHeight(scanner);
        printPyramid(height);
    }

    static int readHeight(Scanner scanner) {
        int height;
        do {
            System.out.print("피라미드 층수 입력 (1~10): ");
            height = safeReadInt(scanner);

            if (height < MIN_HEIGHT || height > MAX_HEIGHT) {
                System.out.println("1~10 사이의 숫자를 입력해 주세요.");
            }
        } while (height < MIN_HEIGHT || height > MAX_HEIGHT);

        return height;
    }

    static void printPyramid(int height) {
        for (int i = 1; i <= height; i++) {
            for (int j = 1; j <= height - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static int safeReadInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("숫자를 입력해 주세요.");
            scanner.next();
        }
        return scanner.nextInt();
    }
}