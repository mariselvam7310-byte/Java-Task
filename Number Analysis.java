import java.util.Scanner;

public class NumberAnalysis {

    static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), temp = n;
        int sum = 0, rev = 0, count = 0, arm = 0;

        while (temp > 0) {
            int d = temp % 10;
            sum += d;
            rev = rev * 10 + d;
            count++;
            temp /= 10;
        }

        temp = n;
        while (temp > 0) {
            arm += Math.pow(temp % 10, count);
            temp /= 10;
        }

        boolean prime = n > 1;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) prime = false;
        }

        System.out.println("===== NUMBER ANALYSIS =====");
        System.out.println("Original Number: " + n);
        System.out.println("Sum of Digits: " + sum);
        System.out.println("Reverse Number: " + rev);
        System.out.println("Digit Count: " + count);
        System.out.println("Palindrome: " + (n == rev ? "Yes" : "No"));
        System.out.println("Armstrong: " + (n == arm ? "Yes" : "No"));
        System.out.println("Prime: " + (prime ? "Yes" : "No"));
        System.out.println("Factorial of Digit Sum: " + factorial(sum));

        sc.close();
    }
}