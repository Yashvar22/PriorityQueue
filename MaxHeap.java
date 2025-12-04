import java.util.ArrayList;

public class MaxHeap {
     private ArrayList<Integer> heap;

    public MaxHeap() {
        heap = new ArrayList<>();
    }
     private int parent(int i){
        return (i-1)/2;
     }
     private int left(int i){
        return 2*i+1;
     }
     private int right(int i){
        return 2*i+2;
     }

     public void insert(int value){
        heap.add(value);
        upheap(heap.size()-1);
     }
     public void upheap(int index){
        if(index==0){
            return ;
        }
        int p=parent(index);
        if(heap.get(index)>heap.get(p)){
            swap(index,p);
            upheap(p);
        }
     }

     //remove element in heap
     public int  remove(){
        if(heap.isEmpty()){
            System.out.println("empty");
            return -1;
        }
       int temp=heap.get(0);
       int last=heap.remove(heap.size()-1);
       if(!heap.isEmpty()){
        heap.set(0,last);
       }
       downheap(0);
       return temp;
     }
     private void downheap(int index){
        int max=index;
        int left=left(index);
        int right=right(index);

        if (left < heap.size() && heap.get(left) > heap.get(max)) {
            max = left;
        }

        if (right < heap.size() && heap.get(right) > heap.get(max)) {
            max= right;
        }
        if(max!=index){
            swap(max,index);
            downheap(max);
        }
     }
    private void swap(int first,int second){
        int temp=heap.get(first);
        heap.set(first,heap.get(second));
        heap.set(second,temp);
    }


    public ArrayList<Integer> heapSort(){
        ArrayList<Integer> data=new ArrayList<>();
         ArrayList<Integer> original = new ArrayList<>(heap);
        while(!heap.isEmpty()){
            data.add(this.remove());
        }
         // Restore original heap
         heap = original;
        return data;
    }
       public void printHeap() {
        System.out.println("Current MinHeap: " + heap);
    }

    public static void main(String[] args) {
          MaxHeap maxHeap = new MaxHeap();

        // Sample unsorted array
        int[] arr = {20, 5, 15, 22, 3, 17};

        for (int val : arr) {
            maxHeap.insert(val);
        }

        maxHeap.printHeap(); // Internal heap structure

        System.out.println("Heap Sort Result (Descending): " + maxHeap.heapSort());

        maxHeap.printHeap();  // Confirm heap is restored
    }
}
