package alvitogamestore.collection;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class LinkedHashMapApp {
    public static void main(String[] args) {
        Map<String, String> map = new LinkedHashMap<>();

        map.put("firstName", "Muhammad");
        map.put("middleName", "Alvito");
        map.put("lastName", "Madisyahputra");

        Set<String> keys = map.keySet();
        for(var key : keys) {
            System.out.println(key);
        }
    }
}
