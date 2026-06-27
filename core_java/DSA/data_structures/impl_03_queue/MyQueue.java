package core_java.DSA.data_structures.impl_03_queue;

public class MyQueue {

    int [] arr;
    int front;
    int size;

    MyQueue(int N){
        arr = new int[N];
    }

    public void add(int val){

        if(size==arr.length){
            System.out.println("Queue Overflow !!!!!");
            return;
        }

        int rear = (front +size)%arr.length;
        arr[rear] = val;
        size++;
    }

    public void remove(){

        if(size==0){
            System.out.println("Queue Underflow !!!!!");
            return ;
        }
        front = (front+1)%arr.length;
        size--;
    }

    public int front(){

        if(size==0)
            return -1;
        return arr[front];
    }

    public int rear(){

        if(size==0)
            return -1;
        int rear_pos =(front+size-1)% arr.length;
        return arr[rear_pos];
    }

    public void print(){

        for(int i =0;i<size;i++){
            int idx= (i+front)% arr.length;
            System.out.println(arr[idx]);
        }
    }


}
