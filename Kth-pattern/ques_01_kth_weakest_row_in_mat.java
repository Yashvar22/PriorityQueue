import java.util.PriorityQueue;

class ques_01_kth_weakest_row_in_mat{

    public static int count(int[] arr) {
        int cnt = 0;
        for (int num : arr) {
            if (num == 1) cnt++;
        }
        return cnt;
    }
  public static int[] kthweakestRow(int[][] arr,int k){
    int m=arr.length;
    PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->{
      if(a[0]!=b[0]){
        return b[0]-a[0];
      }
      return b[1]-a[1];
    });
    for(int i=0;i<m;i++){
      int sol=count(arr[i]);
      pq.add(new int[]{sol,i});
      if(pq.size()>k){
        pq.poll();

      }
    }

    int[] ans=new int[k];
   
     // fill from back (because max heap)
        for (int i = k - 1; i >= 0; i--) {
            ans[i] = pq.poll()[1];
        }

        return ans;
  }
  public static void main(String[] args) {
    
  }
}