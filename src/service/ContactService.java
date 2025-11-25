package service;

import models.Contact;

import java.util.List;

public interface ContactService {
           void addContact(String name,String phone);
           String getContact(String name);
           void removeContact(String name);
           void getAllContacts();
}
