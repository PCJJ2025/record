public class assign0 {
    public static int[][] rangeSum(int[] A) {
        int n = A.length;
        int[][] B = new int[n][n];
        if (n == 0) {
            return B; //
        }
        int[] P = new int[n];
        P[0] = A[0];

        for (int i = 1; i < n; i++) {
            P[i] = P[i - 1] + A[i];
        }

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (i == 0) {
                    B[i][j] = P[j];
                } else {
                    B[i][j] = P[j] - P[i - 1];
                }
            }
        }
        return B;
    }


    public static void main(String[] args) {
        int[] A = {2, 3};
        int[][] B = rangeSum(A);
        // 输出矩阵B（仅输出i≤j的有效元素）
        for (int i = 0; i < B.length; i++) {
            for (int j = 0; j < B[i].length; j++) {
                if (j >= i) {
                    System.out.print(B[i][j] + " ");
                } else {
                    System.out.print("  "); // 对齐输出，空出i>j的位置
                }
            }
            System.out.println();
        }
        // 输出结果应为：
        // 2 5
        //   3
    }
}
