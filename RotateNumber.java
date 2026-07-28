import java.util.Scanner;

public class RotateNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int lastDigit = num % 10;
        int remaining = num / 10;

        // Count digits in the remaining number
        int digits = String.valueOf(remaining).length();

        // Rotate the number
        int rotated = lastDigit * (int) Math.pow(10, digits) + remaining;

        System.out.println("Rotated Number: " + rotated);

        sc.close();
    }

}
