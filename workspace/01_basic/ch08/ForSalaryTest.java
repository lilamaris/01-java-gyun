package ch08;

// 첫 달에 1원을 받고 매달 두 배씩 받을 때
// 3년째 되는 달에는 얼마를 받는가?
public class ForSalaryTest {
    public static void main(String[] args) {
        int i, target = 36;
        long salary;
        for (i = 2, salary = 1; i <= target; i++) {
            salary *= 2;
        }

        System.out.println(salary);
    }
}
