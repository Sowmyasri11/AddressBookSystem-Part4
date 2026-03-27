import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AddressBook {
    private String name;
    private List<Contact> contacts;

    public AddressBook(String name) {
        this.name = name;
        this.contacts = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public boolean addContact(Contact contact) {
        if (findContact(contact.getFirstName(), contact.getLastName()).isPresent()) {
            return false;
        }
        contacts.add(contact);
        return true;
    }

    public Optional<Contact> findContact(String firstName, String lastName) {
        return contacts.stream()
                .filter(c -> c.getFirstName().equalsIgnoreCase(firstName.trim()) && c.getLastName().equalsIgnoreCase(lastName.trim()))
                .findFirst();
    }

    public boolean deleteContact(String firstName, String lastName) {
        Optional<Contact> contact = findContact(firstName, lastName);
        if (contact.isPresent()) {
            contacts.remove(contact.get());
            return true;
        }
        return false;
    }

    public void displayAllContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found in this Address Book.");
            return;
        }
        System.out.println("Contacts in Address Book '" + name + "':");
        contacts.forEach(System.out::println);
    }

    public List<Contact> getContacts() {
        return new ArrayList<>(contacts);
    }
}
