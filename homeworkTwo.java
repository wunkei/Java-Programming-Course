import java.util.Scanner;

public class homeworkTwo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double sales = scanner.nextDouble();
        double bonus = 0;

        if (sales <= 100000) {
            bonus = sales * 0.10;
        } else if (sales <= 200000) {
            bonus = 100000 * 0.10 + (sales - 100000) * 0.075;
        } else if (sales <= 400000) {
            bonus = 100000 * 0.10 + 100000 * 0.075 + (sales - 200000) * 0.05;
        } else if (sales <= 600000) {
            bonus = 100000 * 0.10 + 100000 * 0.075 + 200000 * 0.05 + (sales - 400000) * 0.03;
        } else if (sales <= 1000000) {
            bonus = 100000 * 0.10 + 100000 * 0.075 + 200000 * 0.05 + 200000 * 0.03 + (sales - 600000) * 0.015;
        } else {
            bonus = 100000 * 0.10 + 100000 * 0.075 + 200000 * 0.05 + 200000 * 0.03 + 400000 * 0.015
                    + (sales - 1000000) * 0.01;
        }

        System.out.println(bonus);

        scanner.close();
    }
}
