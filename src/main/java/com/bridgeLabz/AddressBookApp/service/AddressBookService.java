package com.bridgeLabz.AddressBookApp.service;

import com.bridgeLabz.AddressBookApp.dto.AddressBookDTO;
import com.bridgeLabz.AddressBookApp.entity.AddressBookEntity;
import com.bridgeLabz.AddressBookApp.repository.AddressBookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AddressBookService {

    @Autowired
    AddressBookRepository repository;

    public AddressBookEntity addContact(AddressBookDTO dto){

        AddressBookEntity entity = new AddressBookEntity(
                dto.firstName,
                dto.lastName,
                dto.address,
                dto.city,
                dto.state,
                dto.zip,
                dto.phoneNumber,
                dto.email
        );

        return repository.save(entity);
    }
}