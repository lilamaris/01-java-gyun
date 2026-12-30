package ch08;

public class WhileSalaryTest {
    public static void main(String[] args) {
        int month = 1;
        int salary = 1;
        int target = 100_000_000;

        while (salary <= target) {
            salary *= 2;
            month++;
        }

        System.out.println(month + "달부터 급여: " + salary);
    }
}
