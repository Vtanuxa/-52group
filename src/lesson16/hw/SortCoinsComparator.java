package lesson16.hw;

import java.util.Comparator;

public class SortCoinsComparator implements Comparator<Coin> {
    @Override
    public int compare(Coin o1, Coin o2) {
        //Отсортировать монеты по диаметру(от большего к меньшему)
        if (o1.getDiameter() != o2.getDiameter()) {
            return Double.compare(o2.getDiameter(), o1.getDiameter());
        }
        //Отсортировать монеты по году(от меньшего к большему)
        if (o1.getYear() != o2.getYear()) {
            return o1.getYear() - o2.getYear();
        }
        //Отсортировать монеты металлу(по алфавиту от А до Я, от A до Z)
        if (!o1.getMetalName().equals(o2.getMetalName())) {
            return o1.getMetalName().compareTo(o2.getMetalName());
        }
        //Отсортировать монеты по номиналу(от меньшего к большему)
        if (o1.getNominal() != o2.getNominal()) {
            return o1.getNominal() - o2.getNominal();
        }
        return 0;
    }
}
