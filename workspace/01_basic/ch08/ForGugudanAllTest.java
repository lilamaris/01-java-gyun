package ch08;

public class ForGugudanAllTest {
    public static void main(String[] args) {
        int n = 20;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.printf("%2d x %2d = %3d", j, i, j * i);
                if (j < n) System.out.print("\t");
            }
            System.out.println();
        }
    }
}