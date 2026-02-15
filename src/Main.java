//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import model.Contact;
import model.Phone;
import service.ContactService;
import service.PhoneService;
import service.impl.ContactServiceImpl;
import service.impl.PhoneServiceImpl;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        PhoneService phoneService = new PhoneServiceImpl();
        ContactService contactService = new ContactServiceImpl();

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Телефон кошуу");
            System.out.println("2. Бардык телефондор");
            System.out.println("3. Телефонго контакт кошуу");
            System.out.println("4. Контактты аты менен табуу");
            System.out.println("5. Контакттарды сорттоо");
            System.out.println("6. Чыгуу");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Телефон аты: ");
                    String name = scanner.nextLine();

                    System.out.print("Бренд: ");
                    String brand = scanner.nextLine();

                    System.out.println(
                            phoneService.addPhone(new Phone(id, name, brand))
                    );
                    break;

                case 2:
                    List<Phone> phones = phoneService.getAllPhones();

                    for (Phone phone : phones) {
                        System.out.println(phone);
                    }
                    break;

                case 3:
                    System.out.print("Телефон ID: ");
                    int phoneId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Контакт аты: ");
                    String contactName = scanner.nextLine();

                    System.out.print("Номери: ");
                    String number = scanner.nextLine();

                    System.out.println(
                            contactService.addContactToPhone(
                                    phoneId,
                                    new Contact(contactName, number)
                            )
                    );
                    break;

                case 4:
                    System.out.print("Телефон ID: ");
                    int findId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Контакт аты: ");
                    String findName = scanner.nextLine();

                    Contact contact =
                            contactService.findContactByName(findId, findName);

                    System.out.println(contact);
                    break;

                case 5:
                    System.out.print("Телефон ID: ");
                    int sortId = scanner.nextInt();

                    List<Contact> contacts =
                            contactService.sortContactsByName(sortId);

                    if (contacts != null) {
                        for (Contact c : contacts) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 6:
                    System.out.println("Программа жабылды");
                    return;

                default:
                    System.out.println("Туура эмес тандоо");
            }
        }
    }
}
