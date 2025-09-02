import java.util.Scanner;

public class taskB {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 提示用户输入整数
        System.out.print("input an interge：");
        int number = scanner.nextInt();

        // 判断数字符号
        if (number > 0) {
            System.out.println("Positive");
        } else if (number < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }
        System.out.println("This submission belongs to 550130363, PengCheng Liu" );

        scanner.close();
    }
}
