package lesson7;

public class CheapTripDB {
    private Tour[] tours = {
            new Tour("Тайланд", "Бангкок", "самолет", 5, 100_000, 4, "\"только завтрак\""),
            new Tour("Англия", "Лондон", "самолет", 4, 80_000, 2, "\"без питания\""),
            new Tour("Франция", "Париж", "поезд", 7, 300_000, 4, "\"все включено\""),
            new Tour("Индия", "Дели", "поезд", 5, 250_000, 3, "\"все включено\""),
            new Tour("Малайзия", "Пхукет", "самолет", 15, 500_000, 5, "\"все включено\""),
            new Tour("Тайланд", "Паттайя", "самолет", 12, 500_000, 2, "\"все включено\""),
            new Tour("Тайланд", "Бангкок", "самолет", 10, 100_000, 3, "\"без питания\""),
            new Tour("Тайланд", "Пхукет", "самолет", 7, 300_000, 3, "\"все включено\""),
            new Tour("Тайланд", "Крабби", "самолет", 10, 200_000, 5, "\"только завтрак\"")
    };

    public void searchByCountry(String country) {
        for (Tour tour : tours) {
            if (tour.getCountry().equalsIgnoreCase(country)) {
                System.out.println(tour);
            }
        }
    }

    public void searchByCity(String city) {
        for (Tour tour : tours) {
            if (tour.getCity().equalsIgnoreCase(city)) {
                System.out.println(tour);
            }
        }
    }

    public void searchByPrice(int minPrice, int maxPrice) {
        for (Tour tour : tours) {
            int tourPrice = tour.getPrice();
            if (tourPrice >= minPrice && tourPrice <= maxPrice) {
                System.out.println(tour);
            }
        }
    }

    public void searchByStarsPrice(int stars, int price) {
        for (Tour tour : tours) {
            if (price == tour.getPrice() && stars == tour.getStars()) {
                System.out.println(tour);
            }
        }
    }

    public void showAllTouts() {
        for (Tour tour : tours) {
            System.out.println(tour);
        }
    }
}
