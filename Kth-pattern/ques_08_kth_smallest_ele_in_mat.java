import java.util.PriorityQueue;

public class ques_08_kth_smallest_ele_in_mat {
   public static int kSmallestInMatrix(int mat[][], int k) {
        // Write your code here..
          int n = mat.length;
        int m = mat[0].length;

        // Min heap: {value, row, col}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        );

        // Push first row elements
        for (int c = 0; c < m; c++) {
            pq.offer(new int[]{mat[0][c], 0, c});
        }

        int ans = 0;

        // Extract k times
        while (k-- > 0) {
            int[] curr = pq.poll();
            ans = curr[0];

            int r = curr[1];
            int c = curr[2];

            if (r + 1 < n) {
                pq.offer(new int[]{mat[r + 1][c], r + 1, c});
            }
        }

        return ans;
    }
  public static void main(String[] args) {
    
  }
}
