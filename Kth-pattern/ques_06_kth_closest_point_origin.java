import java.util.PriorityQueue;

class ques_06_kth_closest_point_origin{
  public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->b[0]-a[0]);
        for(int[] p:points){
            int dist=p[0]*p[0]+p[1]*p[1];
            pq.offer(new int[]{dist,p[0],p[1]});
            if(pq.size()>k){
                pq.poll();
            }
        }
        int[][]ans=new int[k][2];
        int i=0;
        while(!pq.isEmpty()){
            int[] t=pq.poll();
            ans[i][0]=t[1];
            ans[i][1]=t[2];
            i++;
        }
        return ans;
    }
  public static void main(String[] args) {
    
  }
}