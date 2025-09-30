package alvitogamestore.collection;

import java.util.List;
import java.util.Vector;

public class VectorApp {
    public static void main(String[] args) {
        List<String> names = new Vector<>();
        names.add("Muhammad");
        names.add("Alvito");
        names.add("Madisyahputra");

        for(var name : names) {
            System.out.println(name);
        }
    }
}
