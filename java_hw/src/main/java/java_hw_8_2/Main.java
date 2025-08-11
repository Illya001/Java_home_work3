package java_hw_8_2;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Person p1 = new Person("John", "Smith", 25);
        Person p2 = new Person("Alice", "Brown", 30);
        Person p3 = new Person("Bob", "Taylor", 28);

        Person p4 = new Person("John", "Smith", 25); // same as p1
        Person p5 = new Person("Alice", "Brown", 30); // same as p2

        Set<Person> peopleSet = new HashSet<>();

        peopleSet.add(p1);
        peopleSet.add(p2);
        peopleSet.add(p3);
        peopleSet.add(p4);
        peopleSet.add(p5);

        System.out.println("People in Set:");
        for (Person p : peopleSet) {
            System.out.println(p);
        }

        System.out.println("\nSet size: " + peopleSet.size());
        System.out.println("Contains John Smith? " + peopleSet.contains(new Person("John", "Smith", 25)));

        peopleSet.remove(p3);
        System.out.println("\nAfter removing Bob Taylor:");
        peopleSet.forEach(System.out::println);

        System.out.println("\nIs set empty? " + peopleSet.isEmpty());

        peopleSet.add(new Person("Diana", "Green", 22));
        System.out.println("\nAfter adding Diana Green:");
        peopleSet.forEach(System.out::println);

        peopleSet.clear();
        System.out.println("\nAfter clearing set, is it empty? " + peopleSet.isEmpty());
    }
}

