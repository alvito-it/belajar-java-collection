package alvitogamestore.collection;

import alvitogamestore.collection.data.Person;
import alvitogamestore.collection.data.PersonComparator;

import java.util.Collections;
import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetApp {
    public static void main(String[] args) {
        SortedSet<Person> people = new TreeSet<>();

        people.add(new Person("Muhammad"));
        people.add(new Person("Alvito"));
        people.add(new Person("Madisyahputra"));

        for(var person : people) {
            System.out.println(person.getName());
        }

        SortedSet<Person> immutableSortedSet = Collections.unmodifiableSortedSet(people);

//        immutableSortedSet.add(new Person("Budi")); // ERROR
    }
}
