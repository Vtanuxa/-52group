package lesson17.hw;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("Создадим мапу");
        Map<Integer, String> gates = new HashMap<>();
        System.out.println("Добавим записи");
        gates.put(2, "Стамбул - Париж");
        gates.put(5, "Стамбул - Осло");
        gates.put(7, "Стамбул - Лондон");
        gates.put(4, "Стамбул - Бердск");
        gates.put(8, "Стамбул - Москва");

        System.out.println(gates);
        System.out.println(gates.get(2));
        System.out.println(gates.keySet());
        System.out.println(gates.get(8));
        System.out.println("_______________");
        System.out.println(gates.keySet());
        System.out.println(gates.values());

        for (Integer key : gates.keySet()) {
            System.out.printf("Посадка на рейс \"%s\" осуществляется через gate %d\n", gates.get(key), key);
        }
        System.out.println("+++++");
        for (Map.Entry<Integer, String> entry : gates.entrySet()) {
            System.out.printf("Посадка на рейс \"%s\" осуществляется через gate %d\n", entry.getValue(), entry.getKey());
        }
        System.out.println("+++++\n");
        System.out.println("Есть ли такой рейс?");
        if (gates.containsValue("Стамбул - Осло")) {
            System.out.println("Есть такой рейс");
        } else {
            System.out.println("Нет такого рейса");
        }
        System.out.println("Есть ли такой gate?");
        if (gates.containsKey(0)) {
            System.out.println("Такой gate есть");
        } else {
            System.out.println("Такого гейта нет");
        }
        System.out.println("С помощью тернарного оператора проверим пустая ли мапа");
        System.out.println((gates.isEmpty() ? "да" : "нет"));
        if (gates.isEmpty()) {
            System.out.println("да пусто");
        } else {
            System.out.println("нет, не пустое");
        }
        String empty = gates.isEmpty() ? "да!" : "нет!";
        System.out.println(empty);
    }
}
