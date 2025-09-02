import java.util.Scanner;

public class taskE {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = scanner.nextLine();

        // 反转字符串（使用StringBuilder）
        String reversed = new StringBuilder(str).reverse().toString();
        System.out.println("Reversed string: " + reversed);

        // 检查回文（忽略大小写可加：str.equalsIgnoreCase(reversed)）
        boolean isPalindrome = str.equals(reversed);
        System.out.println("Is palindrome? " + isPalindrome);

        scanner.close();
    }
}
