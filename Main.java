public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.addAccount(new BankAccount("1001", "Alice", 5000));
        bank.addAccount(new BankAccount("1002", "Bob", 3000));

        System.out.println("Bank Accounts:");
        bank.displayAccounts();
    }
}