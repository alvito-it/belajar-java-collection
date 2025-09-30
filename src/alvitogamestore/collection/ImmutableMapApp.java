package alvitogamestore.collection;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ImmutableMapApp {
    public static void main(String[] args) {
        Map<String, String> empty = Collections.emptyMap();
        Map<String, String> single = Collections.singletonMap("name", "Alvito");

        Map<String, String> mutable = new HashMap<>();
        mutable.put("firstname", "Muhammad");
        mutable.put("lastname", "Alvito Madisyahputra");
        Map<String, String> immutable = Collections.unmodifiableMap(mutable);
//        immutable.put("name", "Budi Arie"); // ERROR

        Map<String, String> map = Map.of(
                "firstname", "Muhammad",
                "middlename", "Alvito",
                "lastname", "Madisyahputra"
        );

//        map.put("email", "muhalvito@gmail.com"); // ERROR
    }
}
