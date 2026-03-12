package com.bridgeLabz.AddressBookApp.service;

import com.bridgeLabz.AddressBookApp.dto.AddressBookDTO;
import com.bridgeLabz.AddressBookApp.entity.AddressBook;
import com.bridgeLabz.AddressBookApp.entity.ContactPerson;
import org.springframework.stereotype.Service;

@Service
public class AddressBookService {

    AddressBook addressBook = new AddressBook();

    public ContactPerson addContact(AddressBookDTO dto){

        ContactPerson person = new ContactPerson(
                dto.firstName,
                dto.lastName,
                dto.address,
                dto.city,
                dto.state,
                dto.zip,
                dto.phoneNumber,
                dto.email
        );

        addressBook.addContact(person);

        return person;
    }
    public ContactPerson editContact(String name, AddressBookDTO dto){

        return addressBook.editContact(name, dto);
    }
    public boolean deleteContact(String name) {
        return addressBook.deleteContact(name);
    }
}