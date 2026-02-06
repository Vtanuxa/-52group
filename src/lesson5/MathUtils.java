package lesson5;
/**
 * Создание метод
 *
 * 1 - Модификаторы доступа
 * public - публичный, доступен внутри всего проекта
 * protected - доступен только внутри пакета(папки) или наследников(?)
 * (package) - по умолчанию, доступен только внутри пакета
 * private - доступен только внутри текущего класса
 *
 * 2 - static (необязательный)
 * 3 - возвращаемый тип (void - ничего не возвращает, boolean или int и так далее, указывает, что результатом выполнения
 * данного метода будет какое-то значение того или иного типа данных
 * 4 - название метода (строится в глагольной форме - calculate, print и так далее)
 * 5 - входящие параметры (передаются внутри (), передаются с указанием типа и названия параметра (String name, int age)
 * 6 - тело метода (тот код, который выполняется в рамках данного метода)
 */

public class MathUtils {

    /**
     * Метод рассчета периметра треугольника (с выводом в консоль, не возвращая значение)
     *
     * @param a длина стороны а
     * @param b длина стороны b
     * @param c длина стороны c
     */
    public static void calculateTrianglePerimetrAndPrint(int a, int b, int c) {
        int perimetr = a + b + c;
        System.out.println("Периметр треугольника: " + perimetr);
    }

    /**
     * Метод рассчета периметра треугольника (с возвратом значения - результата выполнения метода)
     *
     * @param a длина стороны а
     * @param b длина стороны b
     * @param c длина стороны c
     */
    public static int calculateTrianglePerimetr(int a, int b, int c) {
        int perimetr = a + b + c;
        return perimetr;
    }

    /**
     * Метод рассчета периметра квадрата (с возвратом значения - результата выполнения метода)
     *
     * @param a длина стороны а
     * @param b длина стороны b
     *
     */
    public static int calculateSquarePerimetr(int a, int b) {
        int perimetr = 2 * (a + b);
        return perimetr;
    }

    /**
     * Метод рассчета периметра круга (с возвратом значения - результата выполнения метода)
     *
     * @param radius радиус круга
     *
     */
    public static double calculateCirclePerimetr(int radius) {
        double perimetr = (int) (2 * Math.PI * radius);
        return perimetr;
    }

    /**
     * Метод рассчета периметра трапеции (с возвратом значения - результата выполнения метода)
     *
     * @param a длина стороны а
     * @param b длина стороны b
     * @param c длина стороны c
     * @param d длина стороны d
     *
     */
    public static int calculateTrapezoidPerimetr(int a, int b, int c, int d) {
        int perimetr = a + b + c + d;
        return perimetr;
    }
    /**
     * Метод рассчета периметра овала (с возвратом значения - результата выполнения метода)
     *
     * @param a длина овала
     * @param b ширина овала
     */
    public static double calculateOvalPerimetr(int a, int b) {
        double perimetr = Math.PI * (a + b);
        return perimetr;
    }

}
