import java.util.*;
public class BankWithdrawal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 5000.0;

        try {
            System.out.println("Current balance: " + balance);
            System.out.print("Enter withdrawal amount: ");
            double amount = sc.nextDouble();

            if (amount > balance) {
                throw new Exception("Insufficient balance!");
            }

            balance -= amount;
            System.out.println("Withdrawal successful. Remaining balance: " + balance);

        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter a numeric value.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}