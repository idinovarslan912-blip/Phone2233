package service.impl;

import database.Database;
import model.Phone;
import service.PhoneService;

import java.util.ArrayList;
import java.util.List;

public class PhoneServiceImpl implements PhoneService {

    @Override
    public String addPhone(Phone phone) {
        Database.phones.add(phone);
        return "Phone кошулду";
    }

    @Override
    public Phone getPhoneById(int phoneId) {
        for (Phone phone : Database.phones) {
            if (phone.getId() == phoneId) {
                return phone;
            }
        }
        return null;
    }

    @Override
    public Phone updatePhoneNameById(int phoneId, String newName) {
        for (Phone phone : Database.phones) {
            if (phone.getId() == phoneId) {
                phone.setName(newName);
                return phone;
            }
        }
        return null;
    }

    @Override
    public List<Phone> getAllPhones() {
        return new ArrayList<>(Database.phones);
    }

    @Override
    public List<Phone> getAllPhonesByBrand(String brand) {
        List<Phone> result = new ArrayList<>();

        for (Phone phone : Database.phones) {
            if (phone.getBrand().equalsIgnoreCase(brand)) {
                result.add(phone);
            }
        }
        return result;
    }

    @Override
    public void deletePhoneById(int phoneId) {
        Phone phoneToDelete = null;

        for (Phone phone : Database.phones) {
            if (phone.getId() == phoneId) {
                phoneToDelete = phone;
            }
        }

        Database.phones.remove(phoneToDelete);
    }
}
