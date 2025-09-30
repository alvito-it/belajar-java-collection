package alvitogamestore.collection;

import java.util.Stack;

public class StackApp {
    public static void main(String[] args) {
        Stack<String> students = new Stack<>();
        students.push("Alvito");
        students.push("Doni");
        students.push("Tim");

        for(var name = students.pop(); name != null; name = students.pop()) {
            System.out.println(name);
        }
    }
}
