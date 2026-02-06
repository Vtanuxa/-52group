package lesson14.hw2;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        System.out.println("Часть 1: Создание наборов данных\n" +
                "Создайте три набора данных (Set) с использованием классов TreeSet<Integer>, HashSet<String> и " +
                "LinkedHashSet<Integer>. Заполните эти наборы различными значениями через цикл for от 0 до 100_000, " +
                "в одном случае Integer, в другом String.\n");
        Set<Integer> treeSet1 = new TreeSet<>();
        Set<String> hashSet1 = new HashSet<>();
        Set<Integer> linkedHashSet1 = new LinkedHashSet<>();

        for (int i = 0; i < 100_000; i++) {
            treeSet1.add(i);
            hashSet1.add(String.valueOf(i));
            linkedHashSet1.add(i);
            System.out.println("treeSet1: " + treeSet1.size() + " элементов");
            System.out.println("hashSet: " + hashSet1.size() + " элементов");
            System.out.println("linkedHashSet: " + linkedHashSet1.size() + " элементов");
        }
        System.out.println("Найдите пересечение двух наборов (например, treeSet1 и hashSet), преобразовав значения " +
                "одного типа в другой (например, строки в числа).\n" +
                "Объедините все три набора в один новый набор.\n" +
                "Удалите элемент из каждого набора.\n" +
                "\n");
        Set<Integer> treeSet2 = new TreeSet<>();
        Set<String> hashSet2 = new HashSet<>();
        Set<Integer> linkedHashSet2 = new LinkedHashSet<>();
        for (int i = 0; i < 10; i++) {
            treeSet2.add(i);
            hashSet2.add(String.valueOf(i * 2));
            linkedHashSet2.add(i * 3);
        }
        System.out.println("treeSet2 " + treeSet2);
        System.out.println("hashSet2 " + hashSet2);
        System.out.println("linkedHashSet2 " + linkedHashSet2);

        Set<Integer> intersectionTreeSetLinkedHashSet = new HashSet<>();
        for (Integer i : treeSet2) {
            if (linkedHashSet2.contains(i)) {
                intersectionTreeSetLinkedHashSet.add(i);
            }
        }
        System.out.println("intersection treeSet2 и linkedHashSet2 : " + intersectionTreeSetLinkedHashSet);

        Set<Integer> intersectionTreeSetHashSet = new HashSet<>();
        for (String stringHashSet2 : hashSet2) {
            int number = Integer.parseInt(stringHashSet2);
            if (treeSet2.contains(number)) {
                intersectionTreeSetHashSet.add(number);
            }
        }
        System.out.println("intersection treeSet и hashSet : " + intersectionTreeSetHashSet);

        Set<Integer> all = new HashSet<>();
        all.addAll(treeSet2);
        for (String forNum : hashSet2) {
            all.add(Integer.parseInt(forNum));
        }
        all.addAll(linkedHashSet2);
        System.out.println("Объединение трех наборов в один новый набор " + all);

//Удаление элемента
        System.out.println("До удаления 1 " + treeSet2);
        System.out.println("До удаления \"12\" " + hashSet2);
        System.out.println("До удаления 27 " + linkedHashSet2);

        treeSet2.remove(1);
        hashSet2.remove("12");
        linkedHashSet2.remove(27);

        System.out.println("Удаление 1 " + treeSet2);
        System.out.println("Удаление \"12\" " + hashSet2);
        System.out.println("Удаление 27 " + linkedHashSet2);
    }
}
