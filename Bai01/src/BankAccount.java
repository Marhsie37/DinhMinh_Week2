public class BankAccount {
    private final String accountNumber;
    private double balance;
    private String ownerName;

    public BankAccount (String accountNumber, String ownerName){
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = 0.0;
    }

    public BankAccount(String accountNumber, String ownerName, double balance){
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        if (balance < 0){
            System.out.println("Error: invalid balance. Balance should be 0 as default value");
        }
        else{
            this.balance = balance;
        }

    }

    public void deposit(double amount){
        if (amount > 0){
            balance += amount;
            System.out.println("Nap thanh cong " + amount + " VND");
        }
        else{
            System.out.println("So tien can nap phai lon hon 0");
        }
    }

    public boolean withdraw(double amount){
        if (amount < 0){
            System.out.println("So tien can rut phai lon hon 0");
            return false;
        }
        if (amount > balance){
            System.out.println("So du khong du");
            return false;
        }
        balance -= amount;
        System.out.println("Rut thanh cong " + amount + "VND");
        return true;
        
    }
    public double getBalance(){
        return balance;
    }

    public String getAccountNumber(){
        return accountNumber;
    }

    public String getOwnerName(){
        return ownerName;
    }

    public void setOwnerName(String ownerName){
        this.ownerName = ownerName;
    }

    public static void main(String[] args){
        BankAccount acc1 = new BankAccount("BA001","Nguyen Duy Khang");
        System.out.println("Account owner: " + acc1.getOwnerName());
        System.out.println("Initial balance: " + acc1.getBalance());
        System.out.println("So tai khoan t2: test nap tien am");
        BankAccount acc2 = new BankAccount("BA002", "Tran Nguyen Duc", -5000);
        System.out.println("Balance: " + acc2.getBalance());

        acc1.deposit(1000);
        System.out.println("So du hien tai: " + acc1.getBalance());
        acc1.deposit(-200);
        acc1.withdraw(500);
        System.out.println("So du hien tai: " + acc1.getBalance());
        acc1.withdraw(600);
        acc1.withdraw(-100);
    }
}