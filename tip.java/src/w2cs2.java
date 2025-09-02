public class w2cs2 {
    public static void main(String[] args) {
        // 1. 声明并初始化两个整数变量a和b（可修改初始值）
        int a = 15;
        int b = 25;

        // 2. 打印交换前的值
        System.out.println("===== Before Exchange =====");
        System.out.println("The value of a：" + a);
        System.out.println("The value of b：" + b);

        // 3. 不使用第三个变量，通过算术运算交换a和b的值
        a = a + b;  // 第一步：a存储两数之和（此时a=15+25=40，b仍为25）
        b = a - b;  // 第二步：用总和减原来的b，得到原来的a，赋值给b（b=40-25=15）
        a = a - b;  // 第三步：用总和减新的b（即原来的a），得到原来的b，赋值给a（a=40-15=25）

        // 4. 打印交换后的值
        System.out.println("\n===== After exchange =====");
        System.out.println("The value of a：" + a);
        System.out.println("The value of b：" + b);
        System.out.println("This submission belongs to 550130363, PengCheng Liu" );
    }
}
