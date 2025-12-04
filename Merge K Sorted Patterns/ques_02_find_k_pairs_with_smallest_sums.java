
import java.util.*;
public class ques_02_find_k_pairs_with_smallest_sums {
  public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        
        List<List<Integer>> res=new ArrayList<>();
        if(nums1.length==0|| nums2.length==0||k==0) return res;

        //{sum,i,j}
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[0]-b[0]);

        for(int i=0;i<nums1.length && i<k;i++){
            pq.offer(new int[]{nums1[i]+nums2[0],i,0});
        }

        while(k-->0 && !pq.isEmpty()){
            int[] top=pq.poll();
            int i=top[1];
            int j=top[2];
            res.add(Arrays.asList(nums1[i],nums2[j]));
            if(j+1<nums2.length){
                pq.add(new int[]{nums1[i]+nums2[j+1],i,j+1});
            }
        }
        return res;
    }
  public static void main(String[] args) {
    
  }
}
