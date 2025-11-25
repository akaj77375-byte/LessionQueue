import service.ContactService;
import serviceImpl.ContactServiceImpl;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContactService contactService = new ContactServiceImpl();

        while (true) {
            System.out.println("""
            ----- МЕНЮ -----
            1. Добавить контакт
            2. Получить контакт по имени
            3. Удалить контакт
            4. Показать все контакты
            5. Выход
            Выберите команду:
            """);

            String choice = sc.nextLine();

            switch (choice) {
                case "1" -> {
                    System.out.print("Введите имя: ");
                    String name = sc.nextLine();
                    System.out.print("Введите телефон: ");
                    String phone = sc.nextLine();
                    contactService.addContact(name, phone);
                }

                case "2" -> {
                    System.out.print("Введите имя: ");
                    String name = sc.nextLine();
                    String result = contactService.getContact(name);
                    if (result != null) {
                        System.out.println("Телефон: " + result);
                    }
                }

                case "3" -> {
                    System.out.print("Введите имя: ");
                    String name = sc.nextLine();
                    contactService.removeContact(name);
                }

                case "4" -> {
                    contactService.getAllContacts();
                }

                case "5" -> {
                    System.out.println("Выход...");
                    return;
                }

                default -> System.out.println("Неверная команда, попробуйте снова.");
            }
        }
    }
}