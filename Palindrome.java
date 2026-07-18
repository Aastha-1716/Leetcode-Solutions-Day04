import java.util.Scanner;

public class Palindrome {

    public static boolean isPalindrome(int x) {

        int reverse = 0;
        int temp = x;

        while (temp > 0) {
            int digit = temp % 10;
            reverse = reverse * 10 + digit;
            temp /= 10;
        }

        if (x == reverse) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int x = sc.nextInt();

        System.out.println(isPalindrome(x));

        sc.close();
    }
}