import java.util.Scanner;

public class taskB {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a non-negative integer n: ");
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
            scanner.close();
            return;
        }

        long factorial = 1;
        int i = 1;
        // while循环计算n!
        while (i <= n) {
            factorial *= i;
            i++;
        }

        System.out.println(n + "! = " + factorial);
        scanner.close();
    }
}