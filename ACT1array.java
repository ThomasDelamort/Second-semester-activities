import java.util.Scanner;
 
public class ACT1array {
    static Scanner in = new Scanner (System.in);
    static int arrAdd;
    public static void main(String[] args) {
        System.out.print("How many numbers do you want to enter? ");
        int arr_size = in.nextInt();
        int numbers[] = new int[arr_size];
        int odd = 0;
        int even = 0;
        int prime = 0;
 
        System.out.println("Enter " + arr_size + " integers: ");
        for (int i = 0; i < arr_size; i++) {
            arrAdd = in.nextInt();
            numbers[i] = arrAdd;
        }
        for (int i = 0; i < arr_size; i++) {
            if (EvenOdd(numbers[i])) {
                even++;
            } else {
                odd++;
            }
        }
        for (int i = 0; i < arr_size; i++) {
            if (Prime(numbers[i])) {
                prime++;
            }
        }
        System.out.println("Even numbers:" + even);
        System.out.println("Odd numbers:" + odd);
        System.out.println("Prime numbers:" + prime);
    }
    public static boolean EvenOdd(int n) {
        if (n %  2 == 0) {
            return true;
        } else {
            return false;
        }
    }
    public static boolean Prime(int n) {
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}