package ch08;

public class WhileTest {
    public static void main(String[] args) {
        int i = 1;
        int num = 5;
        int sum = 0;

        while (i <= num) {
            sum += i;
            System.out.println("i: " + i + ", sum: " + sum);
            i++;
        }

        System.out.println(i + "부터 " + num + "까지의 합계: " + sum);
    }
}
