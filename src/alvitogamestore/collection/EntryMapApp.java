package alvitogamestore.collection;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class EntryMapApp {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();
        map.put("name", "Muhammad Alvito Madisyahputra");
        map.put("age", "22");
        map.put("email", "muhalvito@gmail.com");

        Set< Map.Entry<String, String> > entries = map.entrySet();

        for(var entry : entries) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
