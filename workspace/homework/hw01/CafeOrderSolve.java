package hw01;

import java.util.Scanner;

// [문제 1] 카페 음료 주문 계산기
public class CafeOrderSolve {
    public static final int END_OF_ORDER = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 이곳에 코드를 작성하세요.
        long totalAmount = 0;

        while (true) {
            int choose = chooseMenu(scanner);

            if (choose == END_OF_ORDER) break;

            int unitPrice, amount;

            try {
                unitPrice = getUnitPrice(choose);
                amount = getAmount(scanner);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                continue;
            }

            totalAmount += (long) unitPrice * amount;
        }

        printReceipt(totalAmount);
    }

    static int safeReadInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("숫자를 입력해 주세요.");
            scanner.next();
        }
        return scanner.nextInt();
    }

    static int chooseMenu(Scanner scanner) {
        System.out.println("1. 아메리카노(3000) | 2. 카페라떼(3500) | 3. 바닐라라떼(4000) | 0. 주문 종료");
        System.out.print("메뉴 번호 입력: ");
        return safeReadInt(scanner);
    }

    static int getUnitPrice(int choose) {
        return switch (choose) {
            case 1 -> 3000;
            case 2 -> 3500;
            case 3 -> 4000;
            default -> throw new IllegalArgumentException("잘못된 메뉴 번호입니다.");
        };
    }

    static int getAmount(Scanner scanner) {
        System.out.print("수량 입력: ");
        int amount = safeReadInt(scanner);
        if (amount <= 0) throw new IllegalArgumentException("수량은 1개 이상 입력해 주세요.");
        return amount;
    }

    static void printReceipt(long totalAmount) {
        long discountAmount = totalAmount >= 15000
                ? totalAmount / 10
                : 0;

        System.out.println("총 주문 금액: " + totalAmount + "원");
        System.out.println("할인 금액: " + discountAmount + "원");
        System.out.println("최종 결제 금액: " + (totalAmount - discountAmount) + "원");
    }
}
