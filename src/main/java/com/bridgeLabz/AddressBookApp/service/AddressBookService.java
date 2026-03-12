package com.bridgeLabz.AddressBookApp.service;

import com.bridgeLabz.AddressBookApp.dto.ContactDTO;
import com.bridgeLabz.AddressBookApp.entity.Contact;
import com.bridgeLabz.AddressBookApp.repository.AddressBookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AddressBookService
{

    @Autowired
    private AddressBookRepository repository;

    public Contact addContact(ContactDTO contactDTO)
    {

        Contact contact=new Contact(
                contactDTO.getFirstName(),
                contactDTO.getLastName(),
                contactDTO.getAddress(),
                contactDTO.getCity(),
                contactDTO.getState(),
                contactDTO.getZip(),
                contactDTO.getPhoneNumber(),
                contactDTO.getEmail()
        );

        repository.save(contact);

        return contact;
    }
    
    public Contact updateContact(String firstName,ContactDTO contactDTO)
    {

        Contact contact=repository.findByFirstName(firstName);

        if(contact!=null)
        {
            contact.setLastName(contactDTO.getLastName());
            contact.setAddress(contactDTO.getAddress());
            contact.setCity(contactDTO.getCity());
            contact.setState(contactDTO.getState());
            contact.setZip(contactDTO.getZip());
            contact.setPhoneNumber(contactDTO.getPhoneNumber());
            contact.setEmail(contactDTO.getEmail());
        }

        return contact;
    }
    
    public String deleteContact(String firstName)
    {
        boolean deleted=repository.deleteByFirstName(firstName);

        if(deleted)
        {
            return "Contact deleted successfully";
        }
        else
        {
            return "Contact not found";
        }
    }

    public String welcomeMessage()
    {
        return "Welcome to Address Book Application";
    }

}