package model;

import java.util.ArrayList;
import java.util.List;

public class Phone {

    private int id;
    private String name;
    private String brand;
    private List<Contact> contacts = new ArrayList<>();

    public Phone(int id, String name, String brand) {
        this.id = id;
        this.name = name;
        this.brand = brand;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public List<Contact> getContacts() {
        return contacts;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Phone{id=" + id + ", name='" + name + "', brand='" + brand + "'}";
    }
}


