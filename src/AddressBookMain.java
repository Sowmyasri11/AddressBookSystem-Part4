import java.util.Scanner;

public class AddressBookMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Address Book Program");
        System.out.println("UC2: Add a new contact to address book");

        AddressBook addressBook = new AddressBook("default");

        System.out.println("Enter contact details:");
        System.out.print("First name: ");
        String firstName = sc.nextLine().trim();
        System.out.print("Last name: ");
        String lastName = sc.nextLine().trim();
        System.out.print("Address: ");
        String address = sc.nextLine().trim();
        System.out.print("City: ");
        String city = sc.nextLine().trim();
        System.out.print("State: ");
        String state = sc.nextLine().trim();
        System.out.print("Zip: ");
        String zip = sc.nextLine().trim();
        System.out.print("Phone: ");
        String phone = sc.nextLine().trim();
        System.out.print("Email: ");
        String email = sc.nextLine().trim();

        Contact contact = new Contact(firstName, lastName, address, city, state, zip, phone, email);
        if (addressBook.addContact(contact)) {
            System.out.println("Contact added successfully.");
        } else {
            System.out.println("Contact already exists.");
        }

        addressBook.displayAllContacts();

        sc.close();
    }
}
