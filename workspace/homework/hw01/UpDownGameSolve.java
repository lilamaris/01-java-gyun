package hw01;

import java.util.Scanner;

// [문제 2] 숫자 맞히기 게임
public class UpDownGameSolve {
    public static final int MIN_NUMBER = 1;
    public static final int MAX_NUMBER = 50;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int secret = (int) (Math.random() * MAX_NUMBER) + 1;

        int count = 0;

        while (true) {
            System.out.print("1~50 사이 숫자 입력: ");
            int guess = safeReadInt(scanner);

            if (guess < MIN_NUMBER || guess > MAX_NUMBER) {
                System.out.println("1부터 50 사이의 숫자를 입력해 주세요.");
                continue;
            }

            count++;

            if (guess == secret) break;
            System.out.println(guess > secret ? "DOWN" : "UP");
        }

        System.out.println("정답입니다! " + count + "번 만에 맞췄습니다.");
    }

    static int safeReadInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("숫자를 입력해 주세요.");
            scanner.next();
        }
        return scanner.nextInt();
    }
}