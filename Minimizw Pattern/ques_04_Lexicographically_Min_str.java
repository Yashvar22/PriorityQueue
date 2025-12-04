import java.util.PriorityQueue;

public class ques_04_Lexicographically_Min_str {
  
   public String clearStars(String s) {
        int n = s.length();
        boolean[] removed = new boolean[n];
        char[] arr = s.toCharArray();

        // Min char first, if same char → larger index first
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) return a[0] - b[0];
            return b[1] - a[1];
        });

        for (int i = 0; i < n; i++) {
            if (arr[i] == '*') {
                int[] curr = pq.poll();  // smallest valid char
                removed[curr[1]] = true; // remove that character
                removed[i] = true;       // remove '*'
            } else {
                pq.offer(new int[]{arr[i], i});
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (!removed[i]) sb.append(arr[i]);
        }

        return sb.toString();
    }
   public static void main(String[] args) {
  
 }
  
}
