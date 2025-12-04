import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class ques_04_find_kth_subse {
      public int[] maxSubsequence(int[] nums, int k) {
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[0]-b[0]);
        //step 1:-keep k larget val with their indices
        for(int i=0;i<nums.length;i++){
            pq.offer(new int[]{nums[i],i});
            if(pq.size()>k) pq.poll();
        }

        //step 2: extract remaining k values and sort them by original idx
        List<int[]> list=new ArrayList<>(pq);
        list.sort((a,b)->a[1]-b[1]);
        int[] ans=new int[k];
        for(int i=0;i<k;i++){
            ans[i] = list.get(i)[0];
            
        }
      return ans;
    }
  public static void main(String[] args) {
    
  }
}
