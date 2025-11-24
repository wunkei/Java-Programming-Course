import java.util.Date;
import java.util.Scanner;

public class TestATM {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 创建10个账户，id从100到109，初始余额100
        Account[] accounts = new Account[10];
        for (int i = 0; i < 10; i++) {
            accounts[i] = new Account(100 + i, 100);
        }

        while (true) { // 一直运行
            System.out.print("Enter an id: ");
            int id = input.nextInt();

            // 验证id是否合法
            Account currentAccount = null;
            for (Account acc : accounts) {
                if (acc.getId() == id) {
                    currentAccount = acc;
                    break;
                }
            }

            if (currentAccount == null) {
                System.out.println("Invalid id. Please try again.");
                continue; // 回到输入id
            }

            boolean exit = false;
            while (!exit) {
                // 显示主菜单
                System.out.println("\nMain menu:");
                System.out.println("1: check balance");
                System.out.println("2: withdraw");
                System.out.println("3: deposit");
                System.out.println("4: exit");
                System.out.print("Enter a choice: ");
                int choice = input.nextInt();

                switch (choice) {
                    case 1: // 查询余额
                        System.out.println("The balance is " + currentAccount.getBalance());
                        break;
                    case 2: // 取钱
                        System.out.print("Enter an amount to withdraw: ");
                        double withdrawAmount = input.nextDouble();
                        if (withdrawAmount <= currentAccount.getBalance()) {
                            currentAccount.withDraw(withdrawAmount);
                        } else {
                            System.out.println("Insufficient balance.");
                        }
                        break;
                    case 3: // 存钱
                        System.out.print("Enter an amount to deposit: ");
                        double depositAmount = input.nextDouble();
                        currentAccount.deposit(depositAmount);
                        break;
                    case 4: // 退出菜单
                        exit = true;
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }
        }
    }
}
