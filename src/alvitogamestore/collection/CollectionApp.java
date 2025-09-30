package alvitogamestore.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CollectionApp {
    public static void main(String[] args) {
        Collection<String> collection = new ArrayList<>();

        collection.add("Muhammad");
        collection.add("Alvito");
        collection.add("Madisyahputra");
        collection.addAll(List.of("Elastic", "Container", "Registry"));

        for(var name : collection) {
            System.out.println(name);
        }

        System.out.println("REMOVE");

        collection.remove("Madisyahputra");
        collection.removeAll(List.of("Container", "Registry"));

        for(var name : collection) {
            System.out.println(name);
        }

        System.out.println("CONTAINS");

        System.out.println(collection.contains("Muhammad"));
        System.out.println(collection.containsAll(List.of("Alvito", "Elastic")));

        System.out.println(collection.size());
    }
}
