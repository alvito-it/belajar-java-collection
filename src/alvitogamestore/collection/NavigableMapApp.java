package alvitogamestore.collection;

import java.util.Collections;
import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapApp {
    public static void main(String[] args) {
        NavigableMap<String, String> map = new TreeMap<>();

        map.put("Alvito", "Alvito");
        map.put("Rendi", "Rendi");
        map.put("Medina", "Medina");

        for (var key : map.keySet()) {
            System.out.println(key);
        }

        System.out.println(map.lowerKey("Medina"));
        System.out.println(map.higherKey("Medina"));
        System.out.println(map.floorKey("Luthfi"));
        System.out.println(map.ceilingKey("Luthfi"));

        System.out.println("##################");
        NavigableMap<String, String> mapDesc = map.descendingMap();
        for(var key : mapDesc.keySet()) {
            System.out.println(key);
        }

        NavigableMap<String, String> empty = Collections.emptyNavigableMap();
        NavigableMap<String, String> immutableNavigableMap = Collections.unmodifiableNavigableMap(map);
//        immutableNavigableMap.put("Fariz", "Fariz"); // ERROR
    }
}
