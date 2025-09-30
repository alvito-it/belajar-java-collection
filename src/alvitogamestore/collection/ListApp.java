package alvitogamestore.collection;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListApp {
    public static void main(String[] args) {
        List<String> data = new ArrayList<>();
//        List<String> data2 = new LinkedList<>();

        data.add("Muhammad");
        data.add("Alvito");
        data.add("Madisyahputra");

        data.set(1, "Rizky");

        data.remove(2);

        System.out.println(data.get(1));

        for (var value : data) {
            System.out.println(value);
        }
    }
}
