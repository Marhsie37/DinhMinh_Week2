public class Main {
    public static void main(String[] args){
        Account account = new Account("ACC001",5000000);
        account.addTransaction(new Transaction("T001", 1000000, "2026-01-15"));
        account.addTransaction(new Transaction("T002", 2000000, "2026-01-16"));
        account.addTransaction(new Transaction("T003", 500000, "2026-01-17"));
        System.out.println("Before Hacking:");
        account.printHistory();
        Transaction[] hackedHistory = account.getHistory();
        try {
            hackedHistory[0] = new Transaction("T001", 9999999, "2026-01-15");
            System.out.println("New transaction created with amount = 9999999");
        } catch (Exception e) {
            System.out.println("Data not available: " + e.getMessage());
        }
        try {
            hackedHistory[1] = null;
            System.out.println("Transaction no 2 deleted");
        } catch (Exception e) {
            System.out.println("Can not delete: " + e.getMessage());
        }
        System.out.println("Mang cua hacker sau hack:");
        for (int i = 0; i < hackedHistory.length; i++) {
            Transaction t = hackedHistory[i];
            if (t != null) {
                System.out.println("  " + t.getTransactionId() + ": " + t.getAmount() + " - " + t.getTimestamp());
            } else {
                System.out.println("  [Da bi xoa]");
            }
        }
        account.printHistory();
    }
        
}
