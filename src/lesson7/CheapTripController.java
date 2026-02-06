package lesson7;

import java.util.Scanner;

public class CheapTripController {
    public CheapTripDB db = new CheapTripDB();

    public void start() {
        boolean isContinue = true;
        while (isContinue) {

        System.out.println("===Здраствуйте! Я ваш виртуальный гид!===");
        System.out.println("===Выберите фильтры, по которому хотите найти тур===");
        System.out.println("1 - Поиск по стране");
        System.out.println("2 - Поиск по городу");
        System.out.println("3 - Поиск по цене");
        System.out.println("4 - Поиск по цене и по звездам");
        System.out.println("5 - Показать все туры");
        System.out.println("0 - Выйти из меню");

        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        scanner.nextLine();

            if (choice == 1) {
                System.out.println("Введите, пожалуйста, страну, куда хотите поехать");
                String country = scanner.nextLine();
                db.searchByCountry(country);
            }
            else if (choice == 2) {
                System.out.println("Введите, пожалуйста, город, куда хотите поехать");
                String city = scanner.nextLine();
                db.searchByCity(city);
            }
            else if (choice == 3) {
                System.out.println("Введите, пожалуйста, минимальную цену за тур");
                int minPrice = scanner.nextInt();
                System.out.println("Введите, пожалуйста, максимальную цену за тур");
                int maxPrice = scanner.nextInt();
                db.searchByPrice(minPrice, maxPrice);
            }
            else if (choice == 4) {
                System.out.println("Введите, пожалуйста, желаемое колличество звезд у отеля");
                int stars = scanner.nextInt();
                System.out.println("Введите, пожалуйста желаемый прайс тура");
                int price = scanner.nextInt();
                db.searchByStarsPrice(stars, price);
            }
            else if (choice == 5) {
                db.showAllTouts();
            }
            else if (choice == 0) {
                System.out.println("Всего доброго!");
                isContinue = false;
            } else {
                System.out.println("Нет такого пункта");
            }
        }
    }
}
