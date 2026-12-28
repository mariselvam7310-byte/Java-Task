import java.util.Scanner;

public class ATMCashWithdrawalSystem { public static void main(String[] args) { Scanner sc
= new Scanner(System.in);

        int balance = sc.nextInt();
        int withdrawal = sc.nextInt();

        if (withdrawal <= 0) {
            System.out.println("Invalid Withdrawal Amount");
        } else if (withdrawal % 100 != 0) {
            System.out.println("Amount Must Be Divisible By 100");
        } else if (withdrawal > balance) {
            System.out.println("Insufficient Balance");
        } else {
            balance -= withdrawal;

            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + balance);
        }

        sc.close();
    }

}