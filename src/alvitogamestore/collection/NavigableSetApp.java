package alvitogamestore.collection;

import java.util.Collections;
import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;

public class NavigableSetApp {
    public static void main(String[] args) {
        NavigableSet<String> names = new TreeSet<>();
        names.addAll(Set.of("Muhammad", "Alvito", "Madisyahputra", "Game", "Store"));

        NavigableSet<String> descNames = names.descendingSet();
        NavigableSet<String> headNames = names.headSet("Madisyahputra", true);
        NavigableSet<String> tailNames = names.tailSet("Madisyahputra", true);

        for(var name : tailNames) {
            System.out.println(name);
        }

        NavigableSet<String> empty = Collections.emptyNavigableSet();
//        empty.add("Roy"); // ERROR
        NavigableSet<String> immutableNavigableSet = Collections.unmodifiableNavigableSet(names);
//        immutableNavigableSet.add("Rudi"); // ERROR
    }
}
