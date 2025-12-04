import java.util.PriorityQueue;

public class ques_03_kthLarget {
   private PriorityQueue<Integer> pq;
    private int k;
    public ques_03_kthLarget(int k, int[] nums) {
        pq=new PriorityQueue<>();
        this.k=k;
        for(int x:nums){
            pq.offer(x);
            if(pq.size()>k) pq.poll();
        }
    }
    
    public int add(int val) {
        pq.add(val);
        if(pq.size()>k) pq.poll();
        return pq.peek();
    }
}
