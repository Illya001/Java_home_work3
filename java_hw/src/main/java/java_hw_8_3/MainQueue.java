package java_hw_8_3;

import java.util.LinkedList;
import java.util.Queue;

public class MainQueue {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();

        System.out.println("Adding elements to the queue (offer):");
        queue.offer("Apple");
        queue.offer("Banana");
        queue.offer("Cherry");
        System.out.println(queue);

        System.out.println("\nViewing the first element without removing (peek):");
        System.out.println("Peek: " + queue.peek());

        System.out.println("\nRemoving the first element (poll):");
        System.out.println("Polled: " + queue.poll());
        System.out.println(queue);

        System.out.println("\nChecking if queue contains 'Banana':");
        System.out.println(queue.contains("Banana"));

        System.out.println("\nChecking the size of the queue:");
        System.out.println("Size: " + queue.size());

        System.out.println("\nRemoving all elements (clear):");
        queue.clear();
        System.out.println(queue);

        System.out.println("\nChecking if queue is empty:");
        System.out.println(queue.isEmpty());
    }
}
