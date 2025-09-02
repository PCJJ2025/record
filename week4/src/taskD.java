public class taskD {
    public static void main(String[] args) {
        int sum = 0;

        // 从1开始，每次加2（只遍历奇数），直到不超过50
        for (int i = 1; i <= 50; i += 2) {
            sum += i; // 累加当前奇数到总和
        }

        System.out.println("sum of the odds from 1 to 50：" + sum);
        System.out.println("This submission belongs to 550130363, PengCheng Liu" );
    }
}
