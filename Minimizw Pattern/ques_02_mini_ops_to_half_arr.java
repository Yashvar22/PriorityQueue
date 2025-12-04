import java.util.Collections;
import java.util.PriorityQueue;

public class ques_02_mini_ops_to_half_arr {
   public int halveArray(int[] nums) {
        PriorityQueue<Double> pq = new PriorityQueue<>(Collections.reverseOrder());

        double total = 0.0;
        for (int x : nums) {
            total += x;              // use double (or long) for big sums
            pq.offer((double) x);
        }

        double target = total / 2.0;  // we need to reduce at least half of original sum
        double reduced = 0.0;
        int ops = 0;

        // keep reducing until we've removed at least half the sum
        while (reduced < target) {    // < is enough, not <=
            double max = pq.poll();   // largest current value
            double half = max / 2.0;  // we remove half of it
            reduced += half;          // track how much total we've reduced
            pq.offer(half);           // remaining half goes back
            ops++;
        }

        return ops;
    }
      public static void main(String[] args) {
    
  }
}
