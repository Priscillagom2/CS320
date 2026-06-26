package contactservice;

import java.util.ArrayList;

public class ContactService {

    private ArrayList<Contact> contacts = new ArrayList<>();

    public boolean addContact(Contact contact) {

        for (Contact existingContact : contacts) {
            if (existingContact.getContactId().equals(contact.getContactId())) {
                return false;
            }
        }

        contacts.add(contact);
        return true;
    }

    public boolean deleteContact(String contactId) {

        return contacts.removeIf(contact ->
            contact.getContactId().equals(contactId));
    }

    public boolean updateContact(String contactId,
                                 String firstName,
                                 String lastName,
                                 String phone,
                                 String address) {

        for (Contact contact : contacts) {

            if (contact.getContactId().equals(contactId)) {

                contact.setFirstName(firstName);
                contact.setLastName(lastName);
                contact.setPhone(phone);
                contact.setAddress(address);

                return true;
            }
        }

        return false;
    }

    public Contact getContact(String contactId) {

        for (Contact contact : contacts) {

            if (contact.getContactId().equals(contactId)) {
                return contact;
            }
        }

        return null;
    }
}