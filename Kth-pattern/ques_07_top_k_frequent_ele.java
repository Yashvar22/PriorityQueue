import java.util.HashMap;
import java.util.PriorityQueue;

public class ques_07_top_k_frequent_ele {
  public static int[] KMostFrequent(int n, int k, int[] nums) {
        // Write your code here.
        HashMap<Integer,Integer> mpp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mpp.put(nums[i],mpp.getOrDefault(nums[i],0)+1);
        }

        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[1]-b[1]);
        for(int key:mpp.keySet()){
            pq.add(new int[]{key,mpp.get(key)});
            if(pq.size()>k) pq.poll();
        }

      int[] ans=new int[k];
      int i=0;
      while(!pq.isEmpty()){
        ans[i++]=pq.poll()[0];

      }
      return ans;
    }
  public static void main(String[] args) {
    
  }
}
