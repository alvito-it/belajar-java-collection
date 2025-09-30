package alvitogamestore.collection;

import java.util.Hashtable;
import java.util.Map;

public class HashTableApp {
    public static void main(String[] args) {
        Map<String, String> student1 = new Hashtable<>();
        student1.put("name", "Muhammad Alvito Madisyahputra");

        for(var entry : student1.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
