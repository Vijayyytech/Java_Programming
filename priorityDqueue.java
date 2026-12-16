import java.util.*;

public class priorityDqueue {
    public static void main(String[] args) {
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        dq.offer(25);
        System.out.println(dq);
        dq.offerFirst(50);
        dq.offerLast(90);
        dq.offer(100);
        System.out.println(dq);

        dq.poll();
        System.out.println(dq);
        dq.pollFirst();
        System.out.println(dq);
        dq.pollLast();
        System.out.println(dq);

        System.out.println(dq.contains(100));
        System.out.println(dq.isEmpty());
    }
}
