import java.util.PriorityQueue;

public class ques_09_Kth_largest_xor_coordinate_val {
  public int kthLargestValue(int[][] matrix, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        int m=matrix.length;
        int n=matrix[0].length;
        int[][] px=new int[m][n];
        int xor=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
               xor=matrix[i][j];
               if(i>0) xor=xor^px[i-1][j];
               if(j>0) xor=xor^px[i][j-1];
               if(i>0 && j>0) xor=xor^px[i-1][j-1]; 
               px[i][j]=xor;
               pq.offer(xor);
               if (pq.size() > k) pq.poll();

            }
        }
         return pq.peek();
    }
  public static void main(String[] args) {
    
  }
}
