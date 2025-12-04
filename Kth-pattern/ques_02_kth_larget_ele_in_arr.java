import java.util.PriorityQueue;

public  class ques_02_kth_larget_ele_in_arr{

  public static int kthlargest(int[] arr,int k){
    PriorityQueue<Integer> pq=new PriorityQueue<>();
    for(int x:arr){
      pq.offer(x);
      if(pq.size()>k){
        pq.poll();
      }
    }
    return pq.peek();
  }
  public static void main(String[] args) {
    
  }
}