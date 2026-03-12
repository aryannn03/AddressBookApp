package com.bridgeLabz.AddressBookApp.repository;

import com.bridgeLabz.AddressBookApp.entity.AddressBookEntity;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AddressBookRepository {

    private List<AddressBookEntity> list = new ArrayList<>();

    public AddressBookEntity save(AddressBookEntity entity){
        list.add(entity);
        return entity;
    }

    public List<AddressBookEntity> getAll(){
        return list;
    }
}