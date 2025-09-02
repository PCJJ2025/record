import java.util.Scanner;

public class taskC {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] matrix = new int[3][3]; // 创建3×3数组

        // 输入9个值
        System.out.println("Enter 9 integers for the 3x3 matrix (row by row):");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        // 矩阵形式输出
        System.out.println("\n3x3 Matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrix[i][j] + "\t"); // 制表符对齐
            }
            System.out.println(); // 换行
        }

        scanner.close();
    }
}