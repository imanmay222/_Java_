class MyCircularQueue {
    int arr[];
    int n;
    int front=0;
    int rear=0;
    int ct=0;
    public MyCircularQueue(int k) {
        arr=new int[k];
        Arrays.fill(arr,-1);
        n=k;
    }

    //formula used : (rear-1+n)%n ---> accessing the prev rear element
    //               (use count variable for checking empty or full)
    //               front=(front+1)%n
    //               rear=(rear+1)%n
    
    public boolean enQueue(int value) {
        if(isFull()){
            return false;
        }
        arr[rear]=value;
        rear=(rear+1)%n; //for the circular array
        ct++;
        return true;
    }
    
    public boolean deQueue() {
        if(isEmpty()){
            return false;
        }
        arr[front]=-1;
        front=(front+1)%n;
        ct--;
        return true;
    }
    
    public int Front() {
        return arr[front];//pointing to the same front nly no need to move back. 

    }
    
    public int Rear() {
        return arr[(rear-1+n)%n];
    }
    
    public boolean isEmpty() {
        if(ct==0){
            return true;
        }
        return false;
    }
    
    public boolean isFull() {
        if(ct==n){
            return true;
        }return false;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */