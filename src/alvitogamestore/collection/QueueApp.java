package alvitogamestore.collection;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueApp {
    public static void main(String[] args) {
//        Queue<String> names = new ArrayDeque<>();
//        Queue<String> names = new PriorityQueue<>();
        Queue<String> names = new LinkedList<>();

//        for(int i = 0; i < 20; i++) {
//            names.add(String.valueOf(i));
//        }

        names.add("Muhammad");
        names.add("Alvito");
        names.add("Madisyahputra");

        for(String next = names.poll(); next != null; next = names.poll()) {
            System.out.println(next);
        }

        System.out.println(names.size());
    }
}
