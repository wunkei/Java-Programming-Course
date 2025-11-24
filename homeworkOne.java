import java.util.Scanner;

public class homeworkOne {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        if (a == b && b == c) {
            System.out.println("all same");
        } else if (a != b && a != c && b != c) {
            System.out.println("all different");
        } else {
            System.out.println("neither");
        }

        scanner.close();
    }
}
