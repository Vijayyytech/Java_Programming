import java.util.*;
public class linkedList {
    public static void main(String[] args) {
        Queue<Integer> llist = new LinkedList<>();
        llist.offer(10);
        llist.offer(20);
        llist.offer(30);
        System.out.println(llist);

        llist.poll();
        System.out.println(llist);
    }
}
