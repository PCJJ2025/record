public class taskA {
    public static void main(String[] args) {
        int sum = 0;
        // for循环遍历1-50的奇数（步长为2）
        for (int i = 1; i <= 50; i += 2) {
            sum += i;
        }
        System.out.println("Sum of odd numbers from 1 to 50: " + sum);
    }
}