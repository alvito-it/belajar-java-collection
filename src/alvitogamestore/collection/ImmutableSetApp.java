package alvitogamestore.collection;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

public class ImmutableSetApp {
    public static void main(String[] args) {
        Set<String> empty = Collections.emptySet();
        Set<String> one = Collections.singleton("Alvito");

        Set<String> mutable = new LinkedHashSet<>();
        mutable.add("Muhammad");
        mutable.add("Alvito");
        mutable.add("Madisyahputra");
        Set<String> immutable = Collections.unmodifiableSet(mutable);
//        immutable.remove("Madisyahputra"); // ERROR

        Set<String> names = Set.of("Muhammad", "Alvito", "Madisyahputra");
//        names.add("Rudi"); // ERROR
    }
}
