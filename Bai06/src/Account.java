
public class Account{
    private String accountId;
    private double balance;
    private Transaction[] history;
    private int transactionCount;

    public Account(String accountId, double balance){
        this.accountId = accountId;
        this.balance = balance;
        this.history = new Transaction[100];
        this.transactionCount = 0;
    }
    public void addTransaction(Transaction t){
        if (transactionCount < history.length){
            history[transactionCount] = t;
            transactionCount ++;
        }

    }
    public Transaction[] getHistory(){
        Transaction[] copy = new Transaction[transactionCount];
        for (int i = 0; i < transactionCount; i++){
            Transaction original = history[i];
            copy[i] = new Transaction(original.getTransactionId(), original.getAmount(), original.getTimestamp());

        }
        return copy;
        
    }
    public double getBalance() {
        return balance;
    }

    public String getAccountId() {
        return accountId;
    }
    public void printHistory(){
        System.out.println("Lich su giao dich:");
        for (int i = 0; i < transactionCount; i++){
            Transaction t = history[i];
            System.out.println(" " + t.getTransactionId() + ":" + t.getAmount() + "-" + t.getTimestamp());
        }
    }
}
