package com.bridgeLabz.AddressBookApp.controller;

import com.bridgeLabz.AddressBookApp.service.AddressBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AddressBookController
{

    @Autowired
    private AddressBookService addressBookService;

    @GetMapping("/")
    public String welcome()
    {
        return addressBookService.welcomeMessage();
    }

}