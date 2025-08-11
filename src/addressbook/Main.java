package addressbook;

import java.util.*;

// ================= MODEL =================
class Contact {
    private String name;
    private String phoneNumber;
    private String email;
    private String address;

    public Contact(String name, String phoneNumber, String email, String address) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    @Override
    public String toString() {
        return name + " | " + phoneNumber + " | " + email + " | " + address;
    }
}

// ================= VIEW =================
class ContactView {
    public void displayContacts(List<Contact> contacts) {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
        } else {
            System.out.println("Contacts:");
            for (Contact contact : contacts) {
                System.out.println(contact);
            }
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}

// ================= CONTROLLER =================
class ContactController {
    private List<Contact> contacts;
    private ContactView view;

    public ContactController(ContactView view) {
        this.contacts = new ArrayList<>();
        this.view = view;
    }

    public void addContact(String name, String phone, String email, String address) {
        contacts.add(new Contact(name, phone, email, address));
        view.displayMessage("Contact added successfully.");
    }

    public void editContact(String name, String newPhone, String newEmail, String newAddress) {
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) {
                c.setPhoneNumber(newPhone);
                c.setEmail(newEmail);
                c.setAddress(newAddress);
                view.displayMessage("Contact updated successfully.");
                return;
            }
        }
        view.displayMessage("Contact not found.");
    }

    public void deleteContact(String name) {
        boolean removed = contacts.removeIf(c -> c.getName().equalsIgnoreCase(name));
        if (removed) {
            view.displayMessage("Contact deleted successfully.");
        } else {
            view.displayMessage("Contact not found.");
        }
    }

    public void searchByName(String name) {
        List<Contact> results = new ArrayList<>();
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) {
                results.add(c);
            }
        }
        view.displayContacts(results);
    }

    public void searchByPhone(String phone) {
        List<Contact> results = new ArrayList<>();
        for (Contact c : contacts) {
            if (c.getPhoneNumber().equals(phone)) {
                results.add(c);
            }
        }
        view.displayContacts(results);
    }

    public void searchByEmail(String email) {
        List<Contact> results = new ArrayList<>();
        for (Contact c : contacts) {
            if (c.getEmail().equalsIgnoreCase(email)) {
                results.add(c);
            }
        }
        view.displayContacts(results);
    }

    public void sortContacts(String criteria) {
        switch (criteria.toLowerCase()) {
            case "name":
                contacts.sort(Comparator.comparing(Contact::getName));
                break;
            case "phone":
                contacts.sort(Comparator.comparing(Contact::getPhoneNumber));
                break;
            case "email":
                contacts.sort(Comparator.comparing(Contact::getEmail));
                break;
            default:
                view.displayMessage("Invalid sort criteria.");
                return;
        }
        view.displayContacts(contacts);
    }
}

// ================= MAIN =================
public class Main {
    public static void main(String[] args) {
        ContactView view = new ContactView();
        ContactController controller = new ContactController(view);
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Address Book ---");
            System.out.println("1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Search by Name");
            System.out.println("5. Search by Phone");
            System.out.println("6. Search by Email");
            System.out.println("7. Sort Contacts");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Address: ");
                    String address = sc.nextLine();
                    controller.addContact(name, phone, email, address);
                    break;
                case 2:
                    System.out.print("Name to edit: ");
                    String editName = sc.nextLine();
                    System.out.print("New Phone: ");
                    String newPhone = sc.nextLine();
                    System.out.print("New Email: ");
                    String newEmail = sc.nextLine();
                    System.out.print("New Address: ");
                    String newAddress = sc.nextLine();
                    controller.editContact(editName, newPhone, newEmail, newAddress);
                    break;
                case 3:
                    System.out.print("Name to delete: ");
                    String deleteName = sc.nextLine();
                    controller.deleteContact(deleteName);
                    break;
                case 4:
                    System.out.print("Name to search: ");
                    controller.searchByName(sc.nextLine());
                    break;
                case 5:
                    System.out.print("Phone to search: ");
                    controller.searchByPhone(sc.nextLine());
                    break;
                case 6:
                    System.out.print("Email to search: ");
                    controller.searchByEmail(sc.nextLine());
                    break;
                case 7:
                    System.out.print("Sort by (name/phone/email): ");
                    controller.sortContacts(sc.nextLine());
                    break;
                case 0:
                    System.out.println("Exiting Address Book...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}
