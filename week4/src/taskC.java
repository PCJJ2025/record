import java.util.Scanner;

public class taskC {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 提示用户选择零食
        System.out.println("choose snack（input number1-3）：");
        System.out.println("1 -> Chips");
        System.out.println("2 -> Cookies");
        System.out.println("3 -> Candy");
        int choice = scanner.nextInt();

        // 用switch判断选择并输出结果
        switch (choice) {
            case 1:
                System.out.println("Chips");
                break;
            case 2:
                System.out.println("Cookies");
                break;
            case 3:
                System.out.println("Candy");
                break;
            default:
                System.out.println("Invalid choice");
        }
        System.out.println("This submission belongs to 550130363, PengCheng Liu" );
        scanner.close();
    }
}
