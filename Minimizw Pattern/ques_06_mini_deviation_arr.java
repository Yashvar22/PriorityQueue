import java.util.Collections;
import java.util.PriorityQueue;

public class ques_06_mini_deviation_arr {
      public int minimumDeviation(int[] nums) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        int min=Integer.MAX_VALUE;
        for(int x:nums){
            if(x%2==1){
                x=x*2;
            }
            pq.offer(x);
            min=Math.min(min,x);
        }

        int ans=Integer.MAX_VALUE;
        while(pq.peek()%2==0){
            int max=pq.poll();
           ans=Math.min(ans,max-min);
            max=max/2;
            min=Math.min(min,max);
            pq.offer(max);
        }

        ans=Math.min(ans,pq.peek()-min);
        return ans;
    }
  public static void main(String[] args) {
    
  }
}
