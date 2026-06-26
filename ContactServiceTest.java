package contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    @Test
    public void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main Street");

        assertTrue(service.addContact(contact));
        assertEquals(contact, service.getContact("12345"));
    }

    @Test
    public void testDeleteContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main Street");

        service.addContact(contact);

        assertTrue(service.deleteContact("12345"));
        assertNull(service.getContact("12345"));
    }
}