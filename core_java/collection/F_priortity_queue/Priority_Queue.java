package core_java.collection.F_priortity_queue;

import java.util.PriorityQueue;
import java.util.Queue;

public class Priority_Queue {
    public static void main(String[] args) {

        Queue<Integer> minPQ = new PriorityQueue<>((Integer a, Integer b)->b-a);
        minPQ.add(34);
        minPQ.add(78);
        minPQ.add(31);
        minPQ.add(40);
        minPQ.add(75);

        //Printing the Priority Queue -> Here the order is not guaranteed.
        for(int x: minPQ)
            System.out.print(x+ " ");

        while(!minPQ.isEmpty()){
            System.out.println(minPQ.peek());
            minPQ.poll();
        }




    }





}
