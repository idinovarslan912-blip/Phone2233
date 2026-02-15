package service.impl;

import database.Database;
import model.Contact;
import model.Phone;
import service.ContactService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ContactServiceImpl implements ContactService {

    private Phone findPhone(int phoneId) {
        for (Phone phone : Database.phones) {
            if (phone.getId() == phoneId) {
                return phone;
            }
        }
        return null;
    }

    @Override
    public String addContactToPhone(int phoneId, Contact contact) {
        Phone phone = findPhone(phoneId);

        if (phone != null) {
            phone.getContacts().add(contact);
            return "Контакт кошулду";
        }
        return "Телефон табылган жок";
    }

    @Override
    public Contact findContactByName(int phoneId, String contactName) {
        Phone phone = findPhone(phoneId);

        if (phone != null) {
            for (Contact contact : phone.getContacts()) {
                if (contact.getName().equalsIgnoreCase(contactName)) {
                    return contact;
                }
            }
        }
        return null;
    }

    @Override
    public Contact findContactByPhoneNumber(int phoneId, String phoneNumber) {
        Phone phone = findPhone(phoneId);

        if (phone != null) {
            for (Contact contact : phone.getContacts()) {
                if (contact.getPhoneNumber().equals(phoneNumber)) {
                    return contact;
                }
            }
        }
        return null;
    }

    @Override
    public List<Contact> sortContactsByName(int phoneId) {
        Phone phone = findPhone(phoneId);

        if (phone != null) {
            List<Contact> sortedList = new ArrayList<>(phone.getContacts());

            Collections.sort(sortedList, new Comparator<Contact>() {
                @Override
                public int compare(Contact c1, Contact c2) {
                    return c1.getName().compareToIgnoreCase(c2.getName());
                }
            });

            return sortedList;
        }

        return null;
    }

    @Override
    public void deleteContactByNameFromPhone(int phoneId, String contactName) {
        Phone phone = findPhone(phoneId);

        if (phone != null) {
            Contact contactToDelete = null;

            for (Contact contact : phone.getContacts()) {
                if (contact.getName().equalsIgnoreCase(contactName)) {
                    contactToDelete = contact;
                }
            }

            phone.getContacts().remove(contactToDelete);
        }
    }
}
