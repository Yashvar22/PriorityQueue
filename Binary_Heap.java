public class Binary_Heap {
  static int[] arr;
  static int capacity;
  static int size;
  Binary_Heap(int capacity) {
    this.capacity = capacity; // assign to instance variable
    size = 0;
    arr = new int[capacity];/*Creating a array*/
  }

  public static int parent(int i){
    return (i-1)/2;
  }
  public static  int left(int i){
    return 2*i+1;
  }
  public  static int right(int i){
    return 2*i+2;
  }
  static void insert(int x){
    if(size==capacity){
      System.out.println("hape is full");
      return;
    }
    arr[size]=x;
    upheap(size);
    size++;
  }

  static void upheap(int k) {
    if (k == 0) return;              // reached root

    int p = parent(k);                // parent index
    if (arr[p] > arr[k]) {            // if child > parent, swap
        int temp = arr[p];
        arr[p] = arr[k];
        arr[k] = temp;
        upheap( p);              // recursively move up
    }
}

  static int ExtractMin() {
    if (size <= 0) return Integer.MAX_VALUE;
    if (size == 1) return arr[--size];
    if (size == 1) {
      
      size--;
      return arr[0];
    }
    int mini = arr[0];
    arr[0] = arr[size - 1]; /*Copy last Node value to root Node value*/
    size--;
    Heapify(0); /*Call heapify on root node*/
    return mini;
  }
  static void Heapify(int ind) {
    int ri = right(ind); /*right child*/
    int li = left(ind); /*left child*/
    int smallest = ind; /*intially assume violated value in Min value*/
    if (li < size && arr[li] < arr[smallest])
      smallest = li;
    if (ri < size && arr[ri] < arr[smallest])
      smallest = ri;
    /*smallest will store the minvalue index*/
    /*If the Minimum among the three nodes is the parent itself,
    that is Heap property satisfied so stop else call function recursively on Minvalue node*/
    if (smallest != ind) {
      int temp = arr[ind];
      arr[ind] = arr[smallest];
      arr[smallest] = temp;
      Heapify(smallest);
    }
  }
  static int getMin() {
    return arr[0];
  }
  static void Decreasekey(int i, int val){
    arr[i]=val;
    upheap(i);
  }
  static void Delete(int i) {
    Decreasekey(i, Integer.MIN_VALUE);
    ExtractMin();
  }
  static void print() {
    for (int i = 0; i < size; i++)
      System.out.print(arr[i] + " ");
    System.out.println();
  }

   public static void main(String args[])

  {
    Binary_Heap h = new Binary_Heap(20);
    h.insert(4);
    h.insert(1);
    h.insert(2);
    h.insert(6);
    h.insert(7);
    h.insert(3);
    h.insert(8);
    h.insert(5);
    System.out.println("Min value is " + h.getMin());
    h.insert(-1);
    System.out.println("Min value is " + h.getMin());
    h.Decreasekey(3, -2);
    System.out.println("Min value is " + h.getMin());
    h.ExtractMin();
    System.out.println("Min value is " + h.getMin());
    h.Delete(0);
    System.out.println("Min value is " + h.getMin());
  }

}
