import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Contact> myContacts = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- CONTACT MANAGER ---");
            System.out.println("1. Add Contact");
            System.out.println("2. View All");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("Phone: ");
                String phone = scanner.nextLine();
                
                myContacts.add(new Contact(name, phone));
                System.out.println("Added successfully!");
            } else if (choice == 2) {
                System.out.println("\n--- LIST OF CONTACTS ---");
                for (Contact c : myContacts) {
                    System.out.println(c);
                }
            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            }
        }
        scanner.close();
    }
}
