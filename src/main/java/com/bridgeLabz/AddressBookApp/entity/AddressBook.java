package com.bridgeLabz.AddressBookApp.entity;

import java.util.ArrayList;
import java.util.List;

import com.bridgeLabz.AddressBookApp.dto.AddressBookDTO;

public class AddressBook {

    private List<ContactPerson> contacts = new ArrayList<>();

    public void addContact(ContactPerson person) {
        contacts.add(person);
    }

    public List<ContactPerson> getContacts() {
        return contacts;
    }
    public ContactPerson editContact(String firstName, AddressBookDTO dto) {

        for (ContactPerson person : contacts) {

            if (person.getFirstName().equals(firstName)) {

                person.setLastName(dto.lastName);
                person.setAddress(dto.address);
                person.setCity(dto.city);
                person.setState(dto.state);
                person.setZip(dto.zip);
                person.setPhoneNumber(dto.phoneNumber);
                person.setEmail(dto.email);

                return person;
            }
        }

        return null;
    }
    public boolean deleteContact(String firstName) {

        for (ContactPerson person : contacts) {

            if (person.getFirstName().equals(firstName)) {
                contacts.remove(person);
                return true;
            }
        }

        return false;
    }
}