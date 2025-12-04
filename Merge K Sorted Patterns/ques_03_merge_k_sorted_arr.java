import java.util.*;

public class ques_03_merge_k_sorted_arr {
   public ArrayList<Integer> mergeArrays(int[][] mat) {
        // Code here
        ArrayList<Integer> res=new ArrayList<>();
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[0]-b[0]);
        
        
        for(int i=0;i<mat.length;i++){
            if(mat[i].length>0){
                pq.offer(new int[]{mat[i][0],i,0});
            }
        }
        
        while(!pq.isEmpty()){
            int[] top=pq.poll();
            res.add(top[0]);
            int row=top[1];
            int col=top[2];
            if(col+1<mat[row].length){
                pq.offer(new int[]{mat[row][col+1],row,col+1});
            }
        }
        return res;
        
    }
  public static void main(String[] args) {
    
  }
}
