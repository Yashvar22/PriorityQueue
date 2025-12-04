import java.util.ArrayList;
import java.util.PriorityQueue;

public class ques_05_prime_factorization {
  public static ArrayList<Integer> kthSmallestPrimeFraction(ArrayList<Integer> arr, int k) {
		int n = arr.size();

        // Min heap: stores {i, j}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(
                (double) arr.get(a[0]) / arr.get(a[1]),
                (double) arr.get(b[0]) / arr.get(b[1])
            )
        );

        // Step 1: smallest numerator for each denominator
        for (int j = 1; j < n; j++) {
            pq.offer(new int[]{0, j});
        }

        // Step 2: pop k-1 fractions
        while (--k > 0) {
            int[] top = pq.poll();
            int i = top[0];
            int j = top[1];

            if (i + 1 < j) {
                pq.offer(new int[]{i + 1, j});
            }
        }

        int[] ans = pq.poll();

        // ? FIX: return ArrayList<Integer>, not int[]
        ArrayList<Integer> result = new ArrayList<>();
        result.add(arr.get(ans[0]));
        result.add(arr.get(ans[1]));

        return result;                                              
	}
  public static void main(String[] args) {
    
  }
}
