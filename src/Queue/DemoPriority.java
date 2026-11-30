package Queue;

import java.util.PriorityQueue;

public class DemoPriority {
    static void main(String[] args) {
        PriorityQueue<Integer>  q1 = new PriorityQueue<>();

        q1.add(10);
        q1.add(20);
        q1.add(30);
        q1.add(40);
        q1.add(50);
        q1.add(5);
        q1.add(1);

        System.out.println(q1);
    }
}
