import java.text.DecimalFormat;
public class AccountTest {
    public static void main(String[] args) {
        // Create an account object
        Account account = new Account();
        DecimalFormat twoDecimal = new DecimalFormat("#0.00");
        DecimalFormat threeDecimal = new DecimalFormat("#0.000");

        account.setId(1222);
        account.setBalance(20000);
        account.setAnnualInterestRate(0.045);
        account.withdraw(2500);

        // Deposit $3,000
        account.deposit(3000);

        // Print balance and monthly interest
        System.out.println("Account ID: " + account.getId());
        System.out.println("Balance: $" + account.getBalance());
        System.out.println("Monthly interest: "+ twoDecimal.format(account.getMonthlyInterestRate()));
        System.out.println("Annual interest:"+threeDecimal.format(account.getAnnualInterestRate()));
    }
}
