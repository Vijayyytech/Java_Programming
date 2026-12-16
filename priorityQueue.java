import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class priorityQueue {
    public static void main(String[] args) {
        //Min Heap
     /* Queue<Integer> pq = new PriorityQueue<>();
        pq.offer(100);
        pq.offer(50);
        pq.offer(67);
        pq.offer(70);
        System.out.println(pq);
        pq.poll();
        System.out.println(pq);
        System.out.println(pq.peek()); */

        //Max heap
        Queue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
         pq.offer(100);
        pq.offer(50);
        pq.offer(67);
        pq.offer(70);
        System.out.println(pq);
        pq.poll();
        System.out.println(pq);
        System.out.println(pq.peek());
    }
}
