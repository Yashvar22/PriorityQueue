import java.util.Collections;
import java.util.PriorityQueue;

public class ques_05_minimum_sum_of_squr_diff {
   public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        int n=nums1.length;
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        long k=(long) k1+k2;
        for(int i=0;i<n;i++){
            pq.offer(Math.abs(nums1[i]-nums2[i]));
        }
        while(k>0 && pq.peek()>0){
            int d=pq.poll();
            pq.offer(d-1);
            k--;
        }
        long ans=0;
        while(!pq.isEmpty()){
            long d=pq.poll();

            ans=ans+d*d;
        }
        return ans;
    }
  public static void main(String[] args) {
    
  }
}
