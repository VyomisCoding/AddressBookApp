package com.addressbook.service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.addressbook.model.Contact;
@Service
public class AddressBookService {
    private List<Contact> contacts = new ArrayList<>();
    public Contact addContact(Contact contact) {
        contacts.add(contact);
        return contact;
    }
    public List<Contact> getContacts() {
        return contacts;
    }
    public Contact updateContact(String name, Contact newContact) {
        for (Contact c : contacts) {
            if (c.getFirstName().equals(name)) {
                c.setLastName(newContact.getLastName());
                c.setAddress(newContact.getAddress());
                c.setCity(newContact.getCity());
                c.setState(newContact.getState());
                c.setZip(newContact.getZip());
                c.setPhone(newContact.getPhone());
                c.setEmail(newContact.getEmail());
                return c;
            }
        }
        return null;
    }
    public String deleteContact(String name) {
        contacts.removeIf(c -> c.getFirstName().equals(name));
        return "Deleted";
    }
}