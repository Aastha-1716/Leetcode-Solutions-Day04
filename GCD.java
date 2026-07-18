import java.util.Scanner;

public class GCD {

    public static int findGCD(int[] nums) {

        int minimum = nums[0];
        int maximum = nums[0];

       
        for (int num : nums) {
            if (num < minimum) {
                minimum = num;
            }

            if (num > maximum) {
                maximum = num;
            }
        }

       
        int a = minimum;
        int b = maximum;

        while (a != 0) {
            int remainder = b % a;
            b = a;
            a = remainder;
        }

        return b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.println("GCD of minimum and maximum number: " + findGCD(nums));

        sc.close();
    }
}