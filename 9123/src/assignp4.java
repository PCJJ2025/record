import java.util.ArrayDeque;
import java.util.Deque;

// 请求类
class Request {
    int processingTime;
    // 为了方便测试，增加一个标识字段
    String id;
    public Request(String id, int processingTime) {
        this.id = id;
        this.processingTime = processingTime;
    }
    @Override
    public String toString() {
        return "Request{" + "id='" + id + "', processingTime=" + processingTime + '}';
    }
}

// 图书馆请求管理器
public class assignp4 {
    private Deque<Request> dequeA; // 前半部分
    private Deque<Request> dequeB; // 后半部分
    private int sumA; // 前半部分总处理时间
    private int sumB; // 后半部分总处理时间
    private boolean isOpen; // 图书馆开放状态

    public assignp4() {
        dequeA = new ArrayDeque<>();
        dequeB = new ArrayDeque<>();
        sumA = 0;
        sumB = 0;
        isOpen = true; // 初始开放
    }

    // 添加请求
    public void addRequest(Request r) {
        if (!isOpen) {
            System.out.println("图书馆已关闭，无法添加请求：" + r.id);
            return;
        }
        dequeB.addLast(r);
        sumB += r.processingTime;
        // 维持len(A) ≥ len(B)且差值≤1
        if (dequeB.size() > dequeA.size()) {
            Request move = dequeB.pollFirst();
            dequeA.addLast(move);
            sumA += move.processingTime;
            sumB -= move.processingTime;
        }
    }

    // 处理请求
    public Request processRequest() {
        if (dequeA.isEmpty() && dequeB.isEmpty()) {
            System.out.println("队列已空，无请求可处理");
            return null;
        }
        // 从A头部移除（A始终非空，因len(A) ≥ len(B)且队列非空时至少有一个元素在A）
        Request r = dequeA.pollFirst();
        sumA -= r.processingTime;
        // 维持len(A) ≥ len(B)且差值≤1
        if (dequeA.size() < dequeB.size()) {
            Request move = dequeB.pollFirst();
            dequeA.addLast(move);
            sumA += move.processingTime;
            sumB -= move.processingTime;
        }
        System.out.println("已处理请求：" + r.id);
        return r;
    }

    // 判断前半部分是否更繁忙
    public boolean isFrontBusier() {
        boolean result = sumA > sumB;
        System.out.println("前半部分总时间：" + sumA + "，后半部分总时间：" + sumB + " → 前半部分更繁忙？" + result);
        return result;
    }

    // 关闭图书馆
    public void closeLibrary() {
        isOpen = false;
        System.out.println("图书馆已关闭");
    }

    // 开放图书馆
    public void openLibrary() {
        isOpen = true;
        System.out.println("图书馆已开放");
    }

    // 测试用main函数
    public static void main(String[] args) {
        assignp4 manager = new assignp4();

        // 测试添加请求
        System.out.println("=== 测试添加请求 ===");
        manager.addRequest(new Request("R1", 5)); // 处理时间5分钟
        manager.addRequest(new Request("R2", 3)); // 处理时间3分钟
        manager.addRequest(new Request("R3", 7)); // 处理时间7分钟
        manager.addRequest(new Request("R4", 2)); // 处理时间2分钟
        manager.isFrontBusier(); // 此时队列共4个请求，A含前2个（R1、R2，总时间5+3=8），B含后2个（R3、R4，总时间7+2=9）→ 前半更繁忙？false

        // 测试处理请求
        System.out.println("\n=== 测试处理请求 ===");
        manager.processRequest(); // 处理R1，剩余R2、R3、R4：A含R2、R3（总3+7=10），B含R4（总2）→ 前半更繁忙？true
        manager.isFrontBusier();

        // 测试关闭图书馆
        System.out.println("\n=== 测试关闭图书馆 ===");
        manager.closeLibrary();
        manager.addRequest(new Request("R5", 4)); // 应提示无法添加

        // 测试继续处理请求
        System.out.println("\n=== 继续处理请求 ===");
        manager.processRequest(); // 处理R2，剩余R3、R4：A含R3（总7），B含R4（总2）→ 前半更繁忙？true
        manager.isFrontBusier();
        manager.processRequest(); // 处理R3，剩余R4：A含R4（总2），B空 → 前半更繁忙？true
        manager.isFrontBusier();
        manager.processRequest(); // 处理R4，队列空
        manager.processRequest(); // 提示无请求可处理
    }
}