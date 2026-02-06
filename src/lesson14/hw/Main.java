package lesson14.hw;


import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Создаем новый список ArrayList");
        List<Integer> numberArrayList = new ArrayList<>();
        numberArrayList.add(1);
        numberArrayList.add(8);
        numberArrayList.add(2);
        numberArrayList.add(4);
        numberArrayList.add(99);
        System.out.println(numberArrayList + "\n");

        System.out.println("Создаем новый список LinkedList");
        List<Integer> numberLinkedList = new LinkedList<>();
        numberLinkedList.add(0);
        numberLinkedList.add(80);
        numberLinkedList.add(20);
        numberLinkedList.add(0);
        numberLinkedList.add(99);
        System.out.println(numberLinkedList + "\n");

        CollectionUtils collectionUtils = new CollectionUtilsImpl() {
        };
        System.out.println(collectionUtils.union(numberArrayList, numberLinkedList) + " Объединение двух коллекций с дубликатами");
        System.out.println(collectionUtils.intersection(numberArrayList, numberLinkedList) + " Пересечение двух коллекций с дубликатами");
        System.out.println(collectionUtils.unionWithoutDuplicate(numberArrayList, numberLinkedList) + " Объединение двух коллекций без дубликатов");
        System.out.println(collectionUtils.intersectionWithoutDuplicate(numberArrayList, numberLinkedList) + " Пересечение двух коллекций без дубликатов");
        System.out.println(collectionUtils.difference(numberArrayList, numberLinkedList) + " Разность двух коллекций");
    }
}
