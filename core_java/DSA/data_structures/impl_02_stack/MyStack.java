package core_java.DSA.data_structures.impl_02_stack;

public class MyStack {

    int [] arr;
    int top;
    int size;

    MyStack(int N){

        arr= new int[N];
        top=-1;
    }
    public void push(int val){

        if(top==arr.length-1){
            System.out.println("Stack Overflow!!!!");
            return;
        }
        top++;
        arr[top]=val;
        size++;
    }

    public void pop(){

        if(top==-1){
            System.out.println("Stack Underflow!!!!");
        }
        top--;
        size--;
    }

    public int peek(){
        if(top==-1){
            System.out.println("Stack is Underflow");
            return -1;
        }
        return arr[top];

    }

    public int size(){
        return size;
    }

    public void print(){
        for(int i = top;i>=0;i--){
            System.out.println(arr[i]);
        }
    }
}