package lesson16.hw;


import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        Coin coin1 = new Coin(10, 1960, "Серебро", 20.5);
        Coin coin2 = new Coin(5, 1950, "Золото", 15.5);
        Coin coin3 = new Coin(2, 1995, "Платина", 10.5);
        Coin coin4 = new Coin(17, 1960, "Золото", 20.5);
        Coin coin5 = new Coin(8, 1980, "Медь", 19.5);
        Coin coin6 = new Coin(5, 1950, "Золото", 20.5);

        System.out.println("\nСортировка при помощи внешнего сортировщика");
        Set<Coin> coins = new TreeSet<>(new SortCoinsComparator());
        coins.add(coin1);
        coins.add(coin2);
        coins.add(coin3);
        coins.add(coin4);
        coins.add(coin5);
        coins.add(coin6);

        for (Coin coin : coins) {
            System.out.println(coin);
        }
        System.out.println("___________________________________________________________________");
        System.out.println("\nОтсортировка в виде анонимного класса-сравнителя");
        Set<Coin> coins2 = new TreeSet<>(new Comparator<Coin>() {
            @Override
            public int compare(Coin o1, Coin o2) {
                //Отсортировать монеты по металлу(по алфавиту от Я до А, от Z до A)
                if (!o1.getMetalName().equals(o2.getMetalName())) {
                    return o1.getMetalName().compareTo(o2.getMetalName());
                }
                //Отсортировать монеты по номиналу(от большего к меньшему)
                if (o1.getNominal() != o2.getNominal()) {
                    return o2.getNominal() - o1.getNominal();
                }
                //Отсортировать монеты по диаметру(от меньшего к большему)
                if (o1.getDiameter() != o2.getDiameter()) {
                    return Double.compare(o1.getDiameter(), o2.getDiameter());
                }
                return 0;
            }
        });
        coins2.addAll(coins);
        for (Coin coin : coins2) {
            System.out.println(coin);
        }
    }
}
