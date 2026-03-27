import java.util.Scanner;

public class AddressBookMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Address Book Program");
        System.out.println("UC4: Delete contact by name");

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
        addressBook.addContact(contact);

        System.out.println("Contact added successfully.");
        addressBook.displayAllContacts();

        System.out.print("Do you want to edit this contact? (y/n): ");
        String edit = sc.nextLine().trim();
        if (edit.equalsIgnoreCase("y")) {
            System.out.print("Enter first name of contact to edit: ");
            String editFirst = sc.nextLine().trim();
            System.out.print("Enter last name of contact to edit: ");
            String editLast = sc.nextLine().trim();

            var existing = addressBook.findContact(editFirst, editLast);
            if (existing.isPresent()) {
                Contact c = existing.get();

                System.out.println("Leave blank to keep existing value.");
                System.out.print("Address [" + c.getAddress() + "]: ");
                String newAddress = sc.nextLine().trim();
                if (!newAddress.isEmpty()) c.setAddress(newAddress);
                System.out.print("City [" + c.getCity() + "]: ");
                String newCity = sc.nextLine().trim();
                if (!newCity.isEmpty()) c.setCity(newCity);
                System.out.print("State [" + c.getState() + "]: ");
                String newState = sc.nextLine().trim();
                if (!newState.isEmpty()) c.setState(newState);
                System.out.print("Zip [" + c.getZip() + "]: ");
                String newZip = sc.nextLine().trim();
                if (!newZip.isEmpty()) c.setZip(newZip);
                System.out.print("Phone [" + c.getPhone() + "]: ");
                String newPhone = sc.nextLine().trim();
                if (!newPhone.isEmpty()) c.setPhone(newPhone);
                System.out.print("Email [" + c.getEmail() + "]: ");
                String newEmail = sc.nextLine().trim();
                if (!newEmail.isEmpty()) c.setEmail(newEmail);

                System.out.println("Contact updated.");
            } else {
                System.out.println("Contact not found.");
            }
        }

        addressBook.displayAllContacts();

        System.out.print("Do you want to delete a contact? (y/n): ");
        String delete = sc.nextLine().trim();
        if (delete.equalsIgnoreCase("y")) {
            System.out.print("Enter first name to delete: ");
            String deleteFirst = sc.nextLine().trim();
            System.out.print("Enter last name to delete: ");
            String deleteLast = sc.nextLine().trim();

            if (addressBook.deleteContact(deleteFirst, deleteLast)) {
                System.out.println("Contact deleted successfully.");
            } else {
                System.out.println("Contact not found for deletion.");
            }
        }

        addressBook.displayAllContacts();

        sc.close();
    }
}
