package com.bridgeLabz.AddressBookApp.entity;

import java.util.ArrayList;
import java.util.List;

public class AddressBook {

    private List<ContactPerson> contacts = new ArrayList<>();

    public void addContact(ContactPerson person) {
        contacts.add(person);
    }

    public List<ContactPerson> getContacts() {
        return contacts;
    }
}