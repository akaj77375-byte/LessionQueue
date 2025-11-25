package serviceImpl;

import dataBase.Db;
import models.Contact;
import service.ContactService;

import java.util.List;
import java.util.Map;

public class ContactServiceImpl implements ContactService {
    @Override
    public void addContact(String name,String phone) {
        Db.contact.put(name,phone);
    }

    @Override
    public String getContact(String name) {
        try {
            if (name==null||name.isBlank()){
                throw new NullPointerException("Нельзя писать null");
            }

                if (Db.contact.containsKey(name)){
             return Db.contact.get(name);
                }

        }catch (NullPointerException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public void removeContact(String name) {
        try {
            if (name==null||name.isBlank()){
                throw new NullPointerException("Нельзя писать null");
            }
            if (Db.contact.containsKey(name)){
                Db.contact.remove(name);
            }
        }catch (NullPointerException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void getAllContacts() {
        System.out.println(Db.contact);

    }
}
