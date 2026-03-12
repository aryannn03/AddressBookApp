package com.bridgeLabz.AddressBookApp.controller;

import com.bridgeLabz.AddressBookApp.dto.AddressBookDTO;
import com.bridgeLabz.AddressBookApp.service.AddressBookService;
import com.bridgeLabz.AddressBookApp.entity.ContactPerson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    @Autowired
    AddressBookService service;

    @PostMapping("/create")
    public ContactPerson createContact(@RequestBody AddressBookDTO dto){
        return service.addContact(dto);
    }
    @PutMapping("/edit/{name}")
    public ContactPerson editContact(@PathVariable String name,
                                     @RequestBody AddressBookDTO dto){

        return service.editContact(name, dto);
    }
}