import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class assigp1 {
    public static List<int[]> findPairs(int[] A, int s) {
        Set<Integer> found = new HashSet<>();//suitable integers that have been found
        List<int[]> result = new ArrayList<>();

        for (int num : A) {// num is chosen from first to last one
            int compl = s - num;// num + compl = s
            if (found.contains(compl)) {//public boolean contains(int s)
                result.add(new int[]{compl, num});
            }
            found.add(num);
        }

        return result;
    }

    // Example test case
    public static void main(String[] args) {
        int[] A = {1, 2, 3, 4};
        int s = 5;
        List<int[]> pairs = findPairs(A, s);
        for (int[] pair : pairs) {
            System.out.println("(" + pair[0] + ", " + pair[1] + ")");
        }
        // Output: (1, 4), (2, 3)
    }
}
