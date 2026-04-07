package com.addressbook.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.addressbook.model.Contact;
import com.addressbook.service.AddressBookService;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {
    private final AddressBookService service;

    public AddressBookController(AddressBookService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public Contact addContact(@RequestBody Contact contact) {
        return service.addContact(contact);
    }

    @GetMapping("/all")
    public List<Contact> getContacts() {
        return service.getContacts();
    }

    @PutMapping("/update/{name}")
    public Contact updateContact(@PathVariable String name,
            @RequestBody Contact contact) {
        return service.updateContact(name, contact);
    }

    @DeleteMapping("/delete/{name}")
    public String deleteContact(@PathVariable String name) {

        return service.deleteContact(name);
    }
}