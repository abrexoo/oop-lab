public class Account {

    private int accountno;
    private String owner;
    private double balance;
    // private double amount;
    static int numberOfObjects = 0;

    public Account(int accountno, String owner, double balance) {
        this.accountno = accountno;
        this.owner = owner;
        this.balance = balance;
        numberOfObjects++;
    }

    public void setaccountno(int accountno) {
        this.accountno = accountno;
    }

    public int getaccountno() {
        return accountno;
    }

    public void setowner(String owner) {
        this.owner = owner;
    }

    public String getowner() {
        return owner;
    }

    public void setbalance(double balance) {
        this.balance = balance;
    }

    public double getbalance() {
        return balance;
    }

    public static void getnumberOfObjects(int numberOfObject) {
        numberOfObjects = numberOfObject;
    }

    public static int getnumberOfObjects() {
        return numberOfObjects;
    }

    public static void display(Account a) {

        System.out.println("-----------------------------");
        System.out.println("INFORMATION ABOUT CUSTOMERS");
        System.out.println("-----------------------------");
        System.out.println("Account no: " + a.accountno);
        System.out.println("Owner's Name: " + a.owner);
        System.out.println("Remaining balance: " + a.balance);

    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println(
                    "You deposited an amount of" + amount + " ,and now you have a total balance of " + balance);
        } else {
            System.out.println("Invalid amount number to deposit!!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount < balance) {
            balance = balance - amount;
            System.out.println(
                    "You have debted with an amount of" + amount + " ,and now you have a total balance of " + balance);
        } else if (amount < 0) {
            System.out.println("Please enter a valid amount number!!");
        } else {
            System.out.println("You dont have sufficient amount!!");
        }
    }

}

class Test {

    public static void main(String[] args) {
        Account abebe = new Account(1000, "Abebe kebede", 1000);

        Account.display(abebe);

        abebe.deposit(100);
        abebe.deposit(100);
        abebe.withdraw(200);
        abebe.withdraw(2000);
        abebe.withdraw(-200);
        System.out.println("The number of accounts created by far is " + abebe.getnumberOfObjects());

        Account eyob = new Account(1001, "Eyob alemayehu", 10000);
        System.out.println();

        Account.display(eyob);
        System.out.println("The number of accounts created by far is " + abebe.getnumberOfObjects());
        System.out.println();

        abebe.setowner("kebede");
        System.out.println("new name for abebe: " + abebe.getowner());

        Account.display(abebe);
        System.out.println("The number of accounts created by far is " + Account.getnumberOfObjects());
    }
}