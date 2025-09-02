import java.util.Scanner;

public class taskA {
    public static void main(String[] args) {
        // 创建Scanner对象用于接收用户输入
        Scanner scanner = new Scanner(System.in);

        // 提示用户输入分数
        System.out.print("input score（0-100）：");
        int marks = scanner.nextInt();

        // 使用嵌套if语句判断成绩等级
        if (marks >= 85) {
            System.out.println("High Distinction");
        } else {
            if (marks >= 75) {
                System.out.println("Distinction");
            } else {
                if (marks >= 65) {
                    System.out.println("Credit");
                } else {
                    if (marks >= 50) {
                        System.out.println("Pass");
                    } else {
                        System.out.println("Fail");
                    }
                }
            }
        }
        System.out.println("This submission belongs to 550130363, PengCheng Liu" );
        // 关闭Scanner
        scanner.close();
    }
}
