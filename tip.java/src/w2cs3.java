public class w2cs3 {
    public static void main(String[] args) {
        // 1. 声明并初始化整数变量num（任务指定初始值为-5）
        int num = -5;

        // 2. 定义布尔变量存储判断结果（也可直接在输出时写表达式，单独定义更清晰）
        // 判断num是否为正数、负数、零（三者互斥，用else if逻辑关联）
        boolean isPositive = false;
        boolean isNegative = false;
        boolean isZero = false;

        if (num > 0) {
            isPositive = true;
        } else if (num < 0) {
            isNegative = true;
        } else {
            isZero = true;
        }

        // 判断num是否为偶数（核心逻辑：num % 2 == 0，余数为0则是偶数）
        boolean isEven = (num % 2 == 0);
        // 奇数逻辑：与偶数相反，可用!isEven（逻辑非运算符）简化
        boolean isOdd = !isEven;

        // 3. 格式化打印所有判断结果
        System.out.println("===== The result of judgemnet of  " + num + "  =====");
        System.out.println("whether it is positive：" + isPositive);
        System.out.println("whether it is negative：" + isNegative);
        System.out.println("whether it is zero：" + isZero);
        System.out.println("whether it is even：" + isEven);
        System.out.println("whether it is odd：" + isOdd);
        System.out.println("This submission belongs to 550130363, PengCheng Liu" );
    }
}
