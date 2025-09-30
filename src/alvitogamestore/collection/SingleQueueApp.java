package alvitogamestore.collection;

import alvitogamestore.collection.collection.SingleQueue;

import java.util.Queue;

public class SingleQueueApp {
    public static void main(String[] args) {
        Queue<String> names = new SingleQueue<>();
        System.out.println(names.size());

        names.offer("Alvito");
        names.offer("Roni");
        names.offer("Rizky");

        System.out.println(names.size());
        System.out.println(names.peek());
        System.out.println(names.poll());
        System.out.println(names.poll());
        System.out.println(names.size());
    }
}
