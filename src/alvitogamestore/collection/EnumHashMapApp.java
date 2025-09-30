package alvitogamestore.collection;

import java.util.EnumMap;
import java.util.Map;

public class EnumHashMapApp {
    public static enum Level {
        FREE, STANDARD, PREMIUM, VIP
    }

    public static void main(String[] args) {
        Map<Level, String> map = new EnumMap<>(Level.class);

        map.put(Level.STANDARD, "Yudi");
        map.put(Level.FREE, "Joko");
        map.put(Level.PREMIUM, "Alvito");
        map.put(Level.VIP, "Madisyahputra");

        for (var key : map.keySet()) {
            System.out.println(map.get(key));
        }
    }
}
