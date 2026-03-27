import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class AddressBookMain {
    private static Map<String, AddressBook> addressBooks = new HashMap<>();
    private static AddressBook activeBook;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Address Book Program");
        System.out.println("UC6: Multiple Address Books with name dictionary");

        addressBooks.put("default", new AddressBook("default"));
        activeBook = addressBooks.get("default");

        while (true) {
            showMenu();
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    createAddressBook(sc);
                    break;
                case "2":
                    selectAddressBook(sc);
                    break;
                case "3":
                    listAddressBooks();
                    break;
                case "4":
                    addContact(sc);
                    break;
                case "5":
                    editContact(sc);
                    break;
                case "6":
                    deleteContact(sc);
                    break;
                case "7":
                    displayContacts();
                    break;
                case "8":
                    displayAllBooks();
                    break;
                case "9":
                    System.out.println("Exiting Address Book. Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice, please enter 1-9.");
                    break;
            }
        }
    }

    private static void showMenu() {
        System.out.println();
        System.out.println("Active Address Book: " + activeBook.getName());
        System.out.println("1. Create Address Book (UC6)");
        System.out.println("2. Select Address Book");
        System.out.println("3. List Address Books");
        System.out.println("4. Add Contact (UC1+UC2+UC5)");
        System.out.println("5. Edit Contact (UC3)");
        System.out.println("6. Delete Contact (UC4)");
        System.out.println("7. Display Contacts in Active Book");
        System.out.println("8. Display All Address Books and Contacts");
        System.out.println("9. Exit");
        System.out.print("Enter option: ");
    }

    private static void createAddressBook(Scanner sc) {
        System.out.print("Enter new Address Book name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Address Book name cannot be empty.");
            return;
        }
        if (addressBooks.containsKey(name.toLowerCase())) {
            System.out.println("Address Book with this name already exists.");
            return;
        }
        AddressBook book = new AddressBook(name);
        addressBooks.put(name.toLowerCase(), book);
        activeBook = book;
        System.out.println("Address Book '" + name + "' created and selected.");
    }

    private static void selectAddressBook(Scanner sc) {
        System.out.print("Enter Address Book name to select: ");
        String name = sc.nextLine().trim().toLowerCase();
        AddressBook book = addressBooks.get(name);
        if (book == null) {
            System.out.println("Address Book not found.");
            return;
        }
        activeBook = book;
        System.out.println("Active Address Book is now '" + book.getName() + "'.");
    }

    private static void listAddressBooks() {
        System.out.println("Address Books:");
        for (AddressBook b : addressBooks.values()) {
            System.out.println("- " + b.getName());
        }
    }

    private static void displayContacts() {
        activeBook.displayAllContacts();
    }

    private static void displayAllBooks() {
        System.out.println("All Address Books and Contacts:");
        for (AddressBook b : addressBooks.values()) {
            b.displayAllContacts();
        }
    }

    private static void addContact(Scanner sc) {
        Contact contact = readContact(sc);
        if (contact == null) {
            return;
        }
        boolean added = activeBook.addContact(contact);
        if (added) {
            System.out.println("Contact added to " + activeBook.getName());
        } else {
            System.out.println("Contact already exists (first+last name duplicate).");
        }
    }

    private static Contact readContact(Scanner sc) {
        System.out.print("First Name: ");
        String firstName = sc.nextLine().trim();
        System.out.print("Last Name: ");
        String lastName = sc.nextLine().trim();

        if (firstName.isEmpty() || lastName.isEmpty()) {
            System.out.println("First Name and Last Name cannot be empty.");
            return null;
        }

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

        return new Contact(firstName, lastName, address, city, state, zip, phone, email);
    }

    private static void editContact(Scanner sc) {
        System.out.print("Enter first name of contact to edit: ");
        String firstName = sc.nextLine().trim();
        System.out.print("Enter last name of contact to edit: ");
        String lastName = sc.nextLine().trim();

        Optional<Contact> existing = activeBook.findContact(firstName, lastName);
        if (!existing.isPresent()) {
            System.out.println("Contact not found.");
            return;
        }
        Contact c = existing.get();

        System.out.println("Leave blank to keep existing value.");
        System.out.print("Address [" + c.getAddress() + "]: ");
        String address = sc.nextLine().trim();
        if (!address.isEmpty()) c.setAddress(address);
        System.out.print("City [" + c.getCity() + "]: ");
        String city = sc.nextLine().trim();
        if (!city.isEmpty()) c.setCity(city);
        System.out.print("State [" + c.getState() + "]: ");
        String state = sc.nextLine().trim();
        if (!state.isEmpty()) c.setState(state);
        System.out.print("Zip [" + c.getZip() + "]: ");
        String zip = sc.nextLine().trim();
        if (!zip.isEmpty()) c.setZip(zip);
        System.out.print("Phone [" + c.getPhone() + "]: ");
        String phone = sc.nextLine().trim();
        if (!phone.isEmpty()) c.setPhone(phone);
        System.out.print("Email [" + c.getEmail() + "]: ");
        String email = sc.nextLine().trim();
        if (!email.isEmpty()) c.setEmail(email);

        System.out.println("Contact updated.");
    }

    private static void deleteContact(Scanner sc) {
        System.out.print("Enter first name of contact to delete: ");
        String firstName = sc.nextLine().trim();
        System.out.print("Enter last name of contact to delete: ");
        String lastName = sc.nextLine().trim();

        boolean deleted = activeBook.deleteContact(firstName, lastName);
        if (deleted) {
            System.out.println("Contact deleted.");
        } else {
            System.out.println("Contact not found.");
        }
    }
}
