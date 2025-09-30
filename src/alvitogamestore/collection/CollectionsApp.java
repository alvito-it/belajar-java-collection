package alvitogamestore.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsApp {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.addAll(List.of("Alvito", "Joni", "Budi", "Rafee", "Gelgi", "Dono"));
        System.out.println(names);

        Collections.reverse(names);
        System.out.println(names);

        Collections.shuffle(names);
        System.out.println(names);


        List<Integer> numbers = new ArrayList<>(List.of(1, 2, 5, 8, 3, 4, 2, 7, 6, 7, 8, 9, 1, 3, 2, 5, 4, 3, 6, 4));
        System.out.println(numbers.size());

        System.out.println(Collections.frequency(numbers, 7));

        System.out.println(Collections.max(numbers));

        System.out.println(Collections.min(numbers));

        List<Integer> numbers2 = new ArrayList<>(numbers.size());
        for (int i = 0; i < numbers.size(); i++) {
            numbers2.add(null);
        }
        Collections.copy(numbers2, numbers);
        System.out.println(numbers2);
    }
}
