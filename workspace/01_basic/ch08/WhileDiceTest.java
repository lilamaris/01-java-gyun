package ch08;

import java.util.Random;

public class WhileDiceTest {
    public static void main(String[] args) {
        int num = 0;
        int count = 0;;
        int target = 6;

        while (num != target) {
            num = (int)(Math.random() * 6 + 1);
            count++;
        }
        System.out.println("던진 횟수: " + count);
    }
}
