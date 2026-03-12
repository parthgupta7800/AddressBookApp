package com.bridgeLabz.AddressBookApp.repository;

import com.bridgeLabz.AddressBookApp.entity.Contact;
import java.util.ArrayList;
import java.util.List;

public class AddressBookRepository
{

    private List<Contact> contactList=new ArrayList<>();

    public void save(Contact contact)
    {
        contactList.add(contact);
    }

    public List<Contact> findAll()
    {
        return contactList;
    }

}