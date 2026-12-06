import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class lk13 {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> res = new ArrayList<>();

        for (int[] cur : intervals) {
            if (res.isEmpty() || res.get(res.size() - 1)[1] < cur[0]) {
                res.add(cur);
            } else {
                int[] last = res.get(res.size() - 1);
                last[1] = Math.max(last[1], cur[1]);
            }
        }
        return res.toArray(new int[res.size()][]);
    }

    public static void main(String[] args) {
        lk13 sol = new lk13();

        int[][] test1 = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        int[][] test2 = {{1, 4}, {4, 5}};
        int[][] test3 = {{4, 7}, {1, 4}};

        printArr(sol.merge(test1));
        printArr(sol.merge(test2));
        printArr(sol.merge(test3));
    }

    private static void printArr(int[][] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) System.out.print(",");
            System.out.print("[" + arr[i][0] + "," + arr[i][1] + "]");
        }
        System.out.println("]");
    }
}

