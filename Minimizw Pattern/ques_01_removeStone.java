import java.util.Collections;
import java.util.PriorityQueue;

class ques_01_removeStone{
   public int minStoneSum(int[] piles, int k) {
         PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        // Add all piles
        for (int pile : piles) {
            pq.offer(pile);
        }

        // Perform k operations
        while (k-- > 0) {
            int maxPile = pq.poll();      // largest pile
            int remove = maxPile / 2;     // floor(maxPile / 2)
            maxPile -= remove;
            pq.offer(maxPile);
        }

        // Sum remaining stones
        int sum = 0;
        while (!pq.isEmpty()) {
            sum += pq.poll();
        }

        return sum;
    }
  public static void main(String[] args) {
    
  }
}