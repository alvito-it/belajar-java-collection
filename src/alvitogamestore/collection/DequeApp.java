package alvitogamestore.collection;

import java.util.Deque;
import java.util.LinkedList;

public class DequeApp {
    public static void main(String[] args) {
        // Stack (Tumpukan)
        Deque<String> stack = new LinkedList<>();

        stack.offerLast("Muhammad");
        stack.offerLast("Alvito");
        stack.offerLast("Madisyahputra");

        System.out.println(stack.pollLast());
        System.out.println(stack.pollLast());
        System.out.println(stack.pollLast());

        // Queue (Antrian)
        Deque<String> queue = new LinkedList<>();

        queue.offerLast("Muhammad");
        queue.offerLast("Alvito");
        queue.offerLast("Madisyahputra");

        System.out.println(queue.pollFirst());
        System.out.println(queue.pollFirst());
        System.out.println(queue.pollFirst());
    }
}
