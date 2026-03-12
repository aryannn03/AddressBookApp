package com.bridgeLabz.AddressBookApp.controller;

import com.bridgeLabz.AddressBookApp.dto.AddressBookDTO;
import com.bridgeLabz.AddressBookApp.entity.AddressBookEntity;
import com.bridgeLabz.AddressBookApp.service.AddressBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    @Autowired
    AddressBookService service;

    @PostMapping("/create")
    public AddressBookEntity createContact(@RequestBody AddressBookDTO dto){
        return service.addContact(dto);
    }
}