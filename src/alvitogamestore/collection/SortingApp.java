package alvitogamestore.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortingApp {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Alvito");
        names.add("Rudi");
        names.add("Beni");
        names.add("Coki");
        names.add("Novaldi");

        Collections.sort(names);

//        for(var name : names) {
//            System.out.println(name);
//        }

        Comparator<String> reverseNames = new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o2.compareTo(o1);
            }
        };

        Collections.sort(names, reverseNames);

        for(var name : names) {
            System.out.println(name);
        }
    }
}
