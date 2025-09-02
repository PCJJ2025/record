import java.util.Scanner;

public class taskE {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 提示用户输入数字n
        System.out.print("input a interger which is not negative：");
        int n = scanner.nextInt();

        // 初始化变量：result存储阶乘结果，从1开始；i作为循环计数器
        long result = 1; // 用long避免整数溢出（n稍大时int不够用）
        int i = 1;

        // while循环计算阶乘：当i <= n时，累乘i到result，再让i自增
        while (i <= n) {
            result *= i;
            i++;
        }

        System.out.println(n + "'s factorial is'：" + result);
        System.out.println("This submission belongs to 550130363, PengCheng Liu" );
        scanner.close();
    }
}
