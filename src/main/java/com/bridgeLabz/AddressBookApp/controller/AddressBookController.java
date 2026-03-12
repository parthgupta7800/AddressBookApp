package com.bridgeLabz.AddressBookApp.controller;

import com.bridgeLabz.AddressBookApp.dto.ContactDTO;
import com.bridgeLabz.AddressBookApp.entity.Contact;
import com.bridgeLabz.AddressBookApp.service.AddressBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contact")
public class AddressBookController
{

    @Autowired
    private AddressBookService addressBookService;

    @PostMapping
    public Contact addContact(@RequestBody ContactDTO contactDTO)
    {
        return addressBookService.addContact(contactDTO);
    }

    @PutMapping("/{firstName}")
    public Contact updateContact(@PathVariable String firstName,
                                 @RequestBody ContactDTO contactDTO)
    {
        return addressBookService.updateContact(firstName,contactDTO);
    }
    
    @DeleteMapping("/{firstName}")
    public String deleteContact(@PathVariable String firstName)
    {
        return addressBookService.deleteContact(firstName);
    }

}