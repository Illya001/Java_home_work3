package java_hw_8_1;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Map<String, Person> people = new HashMap<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Commands: addPerson, getPerson, exit");

        while (true) {
            System.out.print("\nEnter command: ");
            String command = scanner.nextLine().trim();

            if (command.equalsIgnoreCase("exit")) {
                System.out.println("Exiting program. Goodbye!");
                break;

            } else if (command.equalsIgnoreCase("addPerson")) {
                System.out.print("Enter surname: ");
                String surname = scanner.nextLine().trim();
                String surnameKey = surname.toUpperCase();

                System.out.print("Enter name: ");
                String name = scanner.nextLine().trim();

                int age;
                while (true) {
                    System.out.print("Enter age: ");
                    String ageInput = scanner.nextLine().trim();
                    try {
                        age = Integer.parseInt(ageInput);
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid age. Please enter a number.");
                    }
                }

                if (people.containsKey(surnameKey)) {
                    System.out.println("A person with this surname already exists: " + people.get(surnameKey));
                    System.out.print("Do you want to replace it? (yes/no): ");
                    String answer = scanner.nextLine().trim().toLowerCase();
                    if (answer.equals("yes")) {
                        people.put(surnameKey, new Person(name, surname, age));
                        System.out.println("Person updated.");
                    } else {
                        System.out.println("Person not updated.");
                    }
                } else {
                    people.put(surnameKey, new Person(name, surname, age));
                    System.out.println("Person added.");
                }

            } else if (command.equalsIgnoreCase("getPerson")) {
                if (people.isEmpty()) {
                    System.out.println("The list is empty.");
                    continue;
                }

                System.out.print("Enter surname: ");
                String surnameSearch = scanner.nextLine().trim();
                String surnameKey = surnameSearch.toUpperCase();

                if (people.containsKey(surnameKey)) {
                    System.out.println("Found: " + people.get(surnameKey));
                } else {
                    System.out.println("No person found with surname: " + surnameSearch);
                    System.out.println("Available surnames: " + people.keySet());
                }

            } else {
                System.out.println("Unknown command. Try again.");
            }
        }

        scanner.close();
    }
}

