import java.util.Date;

// Account
class Account {

    private int id = 0;
    private double balance = 0;
    private static double annualInterestRate = 0; 
    private Date dateCreated;


    public Account() {
        this.dateCreated = new Date(); 
    }


    public Account(int id, double balance) {
        this.id = id;
        this.balance = balance;
        this.dateCreated = new Date(); 
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }


    public static double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public static void setAnnualInterestRate(double annualInterestRate) {
        Account.annualInterestRate = annualInterestRate;
    }


    public Date getDateCreated() {
        return dateCreated;
    }

    public double getMonthlyInterestRate() {
        return annualInterestRate / 12;
    }


    public void withDraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("���㣬�޷�ȡ�");
        }
    }


    public void deposit(double amount) {
        balance += amount;
    }
}


public class TestAccount {
    public static void main(String[] args) {

        Account account = new Account(1122, 20000);
        Account.setAnnualInterestRate(4.5);


        account.withDraw(2500);


        account.deposit(3000);


        System.out.println("账户余额:" + account.getBalance());
        System.out.println("月利率" + account.getMonthlyInterestRate() + "%");
        System.out.println("开户日期:" + account.getDateCreated());
    }
}
