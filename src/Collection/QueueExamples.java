package Collection;

import Collection.SortingUsingComparable.Mobile;

import java.util.PriorityQueue;
import java.util.Queue;

public class QueueExamples {
    public static void main(String[] args) {
        Queue<Integer> queue=new PriorityQueue<>();

        queue.add(7);
        queue.add(8);
        queue.add(2);
        queue.add(9);

        System.out.println("Priority Queue is:"+queue);

        Queue<String> queue2=new PriorityQueue<>();
        queue2.add("nest");
        queue2.add("apple");
        queue2.add("banana");

        System.out.println("Priority queue 2 is:"+queue2);

        Queue<Mobile> mobileQueue=new PriorityQueue<>();
        mobileQueue.add(new Mobile("Apple",1024,80000.0));
        mobileQueue.add(new Mobile("Moto",800,20000.0));
        mobileQueue.add(new Mobile("Samsung",1000,50000.0));

        System.out.println("Mobile queue:"+mobileQueue);
    }
}
