package alvitogamestore.collection;

import java.util.HashMap;
import java.util.Map;

public class HashMapApp {
    public static void main(String[] args) {
        Map<String, String> student = new HashMap<>();
        student.put("Name", "Muhammad Alvito Madisyahputra");
        student.put("Age", "22");
        student.put("email", "muhammadalvito23@gmail.com");

        System.out.println(student.get("Name"));
        System.out.println(Integer.valueOf(student.get("Age")));
        System.out.println(student.get("email"));

        for(var key: student.keySet()) {
            System.out.println(key);
        }
    }
}
