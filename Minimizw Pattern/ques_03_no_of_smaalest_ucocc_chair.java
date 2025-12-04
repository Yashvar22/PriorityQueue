import java.util.Arrays;
import java.util.PriorityQueue;

public class ques_03_no_of_smaalest_ucocc_chair {
   public int smallestChair(int[][] times, int targetFriend) {
        int n=times.length;
        int[][] arr=new int[n][3];
        for(int i=0;i<n;i++){
            arr[i][0]=times[i][0];
            arr[i][1]=times[i][1];
            arr[i][2]=i;
        }

        Arrays.sort(arr,(a,b)->a[0]-b[0]);
        
        PriorityQueue<int[]> occ =
            new PriorityQueue<>((a, b) -> a[0] - b[0]);

        PriorityQueue<Integer> freeChairs=new PriorityQueue<>();

        int nextChair=0;
        for(int[] f:arr){
            int arrival=f[0];
            int leave=f[1];
            int idx=f[2];
            while(!occ.isEmpty() && occ.peek()[0]<=arrival){
                int[] top=occ.poll();
                freeChairs.offer(top[1]);
            }
             int chair;
            if(!freeChairs.isEmpty()){
                chair=freeChairs.poll();
            }
            else{
                chair=nextChair++;
            }

            if(idx==targetFriend){
                return chair;
            }

            occ.offer(new int[]{leave,chair});
        }  
        return -1;                    
    }
  public static void main(String[] args) {
    
  }
}
