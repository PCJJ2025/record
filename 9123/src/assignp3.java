import java.util.Stack;

public class assignp3 {
    public int[] computeSpans(int[] T) {
        if (T == null || T.length == 0) {
            return new int[0];
        }
        int n = T.length;
        int[] S = new int[n];
        Stack<Integer> stack = new Stack<>(); // creat a moonotonic stack, top > botton

        for (int x = 0; x < n; x++) {
            while (!stack.isEmpty() && T[stack.peek()] <= T[x]) {
                stack.pop();
            }

            S[x] = stack.isEmpty() ? (x + 1) : (x - stack.peek());// span: the number of elemnet that is smaller than newest element

            stack.push(x);
        }// promise the newest element is the biggest number in the stack

        return S;
    }

    // 测试示例
    public static void main(String[] args) {
        assignp3 solver = new assignp3();
        int[] T = {30, 35, 40, 38, 35, 42, 37};
        int[] S = solver.computeSpans(T);
        for (int span : S) {
            System.out.print(span + " ");
        }
    }
}