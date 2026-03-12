package com.bridgeLabz.AddressBookApp.service;

import com.bridgeLabz.AddressBookApp.repository.AddressBookRepository;
import org.springframework.stereotype.Service;

@Service
public class AddressBookService
{

    private AddressBookRepository repository=new AddressBookRepository();

    public String welcomeMessage()
    {
        return "Welcome to Address Book Application";
    }

}