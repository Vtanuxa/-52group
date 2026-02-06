package lesson17;

public class FridgeExample {
    public static void main(String[] args) {
        System.out.println("Домашняя работа:" +
                "Положить продукт в холодильник\n" +
                "Взять продукт из холодильника\n" +
                "Вывести вес всех продуктов в холодильнике(сумма)\n" +
                "Вывести вес конкретного продукта в холодильнике\n" +
                "Вывести наименование продукта, который закончится первым\n" +
                "Вывести наименование продукта, которого больше всего\n" +
                "Вывести все продукты (название + вес) по алфавиту от Я до А\n" +
                "Вывести все продукты (название + вес) по весу от большего к меньшему\n");

        Fridge fridge = new Fridge();
        fridge.addProduct("Банан", 200);
        fridge.addProduct("Масло", 500);
        fridge.addProduct("Банан", 400);
        fridge.addProduct("Йогурт", 150);
        fridge.addProduct("Колбаса", 2000);
        fridge.addProduct("Хлеб", 200);

        System.out.println("Все продукты в холодильнике: ");
        fridge.printAllProductsFromZToA();
        fridge.takeProduct("Йогурт", 50);
        fridge.takeProduct("Хлеб", 200);
        System.out.println("Все продукты после того как взяли Йогурт 50 грамм и Хлеб 200 грамм");
        fridge.printAllProductsFromZToA();

        System.out.println("Самый минимальный веc: " + fridge.lessWeightOfProduct() + " грамм");
        //System.out.println("Самый максимальный веc: " + fridge.moreWeightOfProduct() + " грамм");

        System.out.println("Вес всех продуктов в холодильнике: " + fridge.totalWeight() + " граммов");

        System.out.println("\nВывести все продукты (название + вес) по алфавиту от Я до А");
        fridge.printAllProductsFromZToA();

        //fridge.weightOfProduct();






    }
}
