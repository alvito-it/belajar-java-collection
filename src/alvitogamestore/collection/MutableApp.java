package alvitogamestore.collection;

import alvitogamestore.collection.data.Person;

import java.util.List;

public class MutableApp {
    public static void main(String[] args) {
        Person person = new Person("Alvito");

        person.addHobby("Game");
        person.addHobby("Movie");
        person.addHobby("Experiment Technology");
        person.addHobby("Coding");

        doSomethingWithHobbies(person.getHobbies());

        for (var hobby : person.getHobbies()) {
            System.out.println(hobby);
        }
    }

    public static void doSomethingWithHobbies(List<String> hobbies) {
        hobbies.add("This is not hobby");
    }
}
