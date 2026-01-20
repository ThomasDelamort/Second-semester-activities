import java.util.Scanner;

public class ACT5Recursion {
    static Scanner in = new Scanner (System.in);
    static int even_count = 0;
    public static void main(String[] args) {
        System.out.print("Enter a positive integer: ");
        int n = in.nextInt();

        int sumEvenDigit = sumEvenDigit(n);
        System.out.println("Sum of even digits: " + sumEvenDigit);
    }
    public static int sumEvenDigit(int num) {
        if (num == 0) {
            return 0;
        } else {
            int digit = num % 10;
            if (digit % 2 == 0) {
                return digit + sumEvenDigit(num / 10);
            } else {
                return sumEvenDigit(num /10);
            }
        }
    }
}
