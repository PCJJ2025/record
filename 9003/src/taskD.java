import java.util.Scanner;

public class taskD {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter start of range: ");
        int start = scanner.nextInt();
        System.out.print("Enter end of range: ");
        int end = scanner.nextInt();

        System.out.println("Armstrong numbers between " + start + " and " + end + ":");
        for (int num = start; num <= end; num++) {
            if (isArmstrong(num)) {
                System.out.print(num + " ");
            }
        }

        scanner.close();
    }

    // 辅助方法：判断是否为阿姆斯特朗数（各位数字的n次方和等于自身，n为位数）
    private static boolean isArmstrong(int num) {
        if (num < 0) return false;
        int original = num;
        int digits = String.valueOf(num).length(); // 获取数字位数
        int sum = 0;

        while (num > 0) {
            int digit = num % 10; // 取末位数字
            sum += (int) Math.pow(digit, digits); // 累加位数次方
            num /= 10; // 移除末位
        }

        return sum == original;
    }
}