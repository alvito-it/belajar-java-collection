package alvitogamestore.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ImmutableApp {
    public static void main(String[] args) {
        List<String> one = Collections.singletonList("Satu");
        List<String> empty = Collections.emptyList();

        List<String> mutable = new ArrayList<>();
        mutable.add("Muhammad");
        mutable.add("Alvito");
        mutable.add("Madisyahputra");
        List<String> immutable = Collections.unmodifiableList(mutable);

        List<String> names = List.of("Muhammad", "Alvito", "Madisyahputra");
//        names.add("Roy"); // ERROR
    }
}
