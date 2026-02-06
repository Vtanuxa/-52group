package lesson17;

import java.util.*;

public class Fridge {
    private Map<String, Integer> products = new HashMap<>();

    /**
     * Положить продукт в холодильник
     *
     * @param product
     * @param weight
     */
    public void addProduct(String product, int weight) {
        if (products.containsKey(product)) {
            int currentWeight = products.get(product);
            products.put(product, currentWeight + weight);
        } else {
            products.put(product, weight);
        }
    }

    /**
     * Взять продукт из холодильника
     *
     * @param product
     * @param weight
     */
    public void takeProduct(String product, int weight) {
        if (products.containsKey(product)) {
            int currentWeight = products.get(product);
            products.put(product, currentWeight - weight);
        } else {
            products.put(product, weight);
        }
    }

    /**
     * Вывести вес всех продуктов в холодильнике(сумма)
     */
    public int totalWeight() {
        List<Integer> weights = new ArrayList<>(products.values());
        Integer weightProduct = 0;
        for (Integer weightOfProduct : weights) {
            weightProduct = weightProduct + weightOfProduct;
        }
        return weightProduct;
    }

    /**
     * Вывести вес конкретного продукта в холодильнике
     */
    public void weightOfProduct() {
        System.out.println("Введите тот продукт, вес которого желаете узнать");
        Scanner scanner = new Scanner(System.in);
        String product = scanner.nextLine();
        if (products.containsKey(product)) {
            int weight = products.get(product);
            System.out.println(product + " " + weight + " грамм");
        } else {
            System.out.println("Нет такого продукта");
        }
    }

    /**
     * Вывести наименование продукта, который закончится первым
     */
    public String lessWeightOfProduct() {
        if (products.isEmpty()) {
            return "Холодильник пуст";
        }
        String minProduct = null;
        int minWeight = Integer.MAX_VALUE;

        for (Map.Entry<String, Integer> entry : products.entrySet()) {
            if (entry.getValue() < minWeight) {
                minWeight = entry.getValue();
                minProduct = entry.getKey();
            }
        }
        return minProduct + " (" + minWeight + "г)";
    }
        /**
     * Вывести наименование продукта, которого больше всего
     */
    public void moreWeightOfProduct() {
        Map.Entry<String, Integer> entry = products.entrySet().iterator().next();
        int weight = entry.getValue();
        int maxWeight = 0;
        for (int i = 0; i < weight; i++) {
            if (weight > maxWeight) {
                maxWeight = weight+maxWeight;
            }
        }
    }


    /**
     * Вывести все продукты (название + вес) по алфавиту от Я до А
     */
    public void printAllProductsFromZToA() {
        Set<String> productNames = new TreeSet<>(Comparator.reverseOrder());
        productNames.addAll(products.keySet());
        productNames.forEach(productName -> System.out.println(productName + " - " + products.get(productName)));

        //То же самое
//        for (String productName : productNames) {
//            System.out.println(productName + " - " + products.get(productName));
//        }
//    }
    }
    /**
     * Вывести все продукты (название + вес) по весу от большего к меньшему
     */
    public void printAllProductOfWeightDesc() {

    }
}