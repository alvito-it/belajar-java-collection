package alvitogamestore.collection;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class MapDefaultMethodApp {
    public static void main(String[] args) {
        Map<String, String> students = new HashMap<>();
        students.put("name", "Muhammad Alvito Madisyahputra");
        students.put("age", "22");
        students.put("city", "Bekasi");

        students.forEach(new BiConsumer<String, String>() {
            @Override
            public void accept(String key, String value) {
                System.out.println(key + ": " + value);
            }
        });
    }
}
