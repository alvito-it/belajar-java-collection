package alvitogamestore.collection;

import java.util.Collections;
import java.util.Comparator;
import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapApp {
    public static void main(String[] args) {
        Comparator<String> stringComparator = new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o2.compareTo(o1);
            }
        };

        SortedMap<String, String> map = new TreeMap<>(stringComparator);
        map.put("name", "Alvito");
        map.put("age", "22");
        map.put("email", "muhalvito@gmail.com");

        for(var key : map.keySet()) {
            System.out.println(key);
        }

        SortedMap<String, String> empty = Collections.emptySortedMap();

        SortedMap<String, String> immutableSortedMap = Collections.unmodifiableSortedMap(map);
//        immutableSortedMap.put("city", "Bekasi"); // ERROR
    }
}
