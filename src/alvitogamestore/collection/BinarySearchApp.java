package alvitogamestore.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class BinarySearchApp {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(1000);
        for(int i = 0; i < 1000; i++) {
            numbers.add(i);
        }

        int index = Collections.binarySearch(numbers, 420);
        System.out.println(index);

        Comparator<Integer> reverseNumbers = new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2.compareTo(o1);
            }
        };

        int index2 = Collections.binarySearch(numbers, 850, reverseNumbers);
        System.out.println(index2);
    }
}
