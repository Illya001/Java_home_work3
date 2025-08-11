package java_hw_8_3;

import java.util.ArrayDeque;
import java.util.Deque;

public class MainDeque {
    public static void main(String[] args) {
        Deque<String> deque = new ArrayDeque<>();

        System.out.println("Adding elements to the front and back:");
        deque.addFirst("Apple");
        deque.addLast("Banana");
        deque.addLast("Cherry");
        System.out.println(deque);

        System.out.println("\nViewing the first element without removing (peekFirst):");
        System.out.println(deque.peekFirst());

        System.out.println("\nViewing the last element without removing (peekLast):");
        System.out.println(deque.peekLast());

        System.out.println("\nRemoving the first element (pollFirst):");
        System.out.println(deque.pollFirst());
        System.out.println(deque);

        System.out.println("\nRemoving the last element (pollLast):");
        System.out.println(deque.pollLast());
        System.out.println(deque);

        System.out.println("\nAdding new elements to demonstrate contains():");
        deque.add("Orange");
        deque.add("Grape");
        System.out.println(deque);
        System.out.println("Contains 'Orange'? " + deque.contains("Orange"));

        System.out.println("\nChecking the size of the deque:");
        System.out.println("Size: " + deque.size());

        System.out.println("\nClearing deque:");
        deque.clear();
        System.out.println(deque);

        System.out.println("\nChecking if deque is empty:");
        System.out.println(deque.isEmpty());
    }
}


