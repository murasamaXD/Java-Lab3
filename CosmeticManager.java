//Мій варіант 3 лабораторної - 5
import java.util.Arrays;
import java.util.Comparator;

/**
 * Клас CosmeticManager містить точку входу в програму.
 * Виконує створення, сортування та пошук у масиві об'єктів Cosmetic[cite: 39, 40, 41].
 */
public class CosmeticManager {
    /**
     * Головний метод програми.
     * * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        try {
            // Створення масиву згідно з варіантом завдання
            Cosmetic[] products = {
                    new Cosmetic("L'Oreal", "Revitalift", "Крем", 450.0, 50),
                    new Cosmetic("Maybelline", "Fit Me", "Тональний крем", 250.0, 30),
                    new Cosmetic("L'Oreal", "Hyaluron", "Сироватка", 600.0, 30),
                    new Cosmetic("Chanel", "No 5", "Парфуми", 3500.0, 100),
                    new Cosmetic("Maybelline", "Colossal", "Туш", 300.0, 10)
            };

            /* * Сортування масиву стандартними засобами Java[cite: 40].
             * 1. За брендом (за зростанням).
             * 2. За ціною (за спаданням) через reversed().
             */
            Arrays.sort(products, Comparator
                    .comparing(Cosmetic::getBrand)
                    .thenComparing(Comparator.comparing(Cosmetic::getPrice).reversed()));

            System.out.println("Відсортований масив за брендом (зрост.) та ціною (спад.):");
            for (Cosmetic p : products) {
                System.out.println(p);
            }

            // Пошук ідентичного об'єкта в масиві [cite: 41]
            Cosmetic target = new Cosmetic("L'Oreal", "Hyaluron", "Сироватка", 600.0, 30);
            System.out.println("\nШукаємо ідентичний об'єкт: " + target);

            findAndPrint(products, target);

        } catch (Exception e) {
            System.err.println("Помилка під час виконання: " + e.getMessage());
        }
    }

    /**
     * Допоміжний метод для пошуку об'єкта в масиві.
     * * @param products масив для пошуку
     * @param target об'єкт-еталон
     */
    private static void findAndPrint(Cosmetic[] products, Cosmetic target) {
        boolean found = false;
        for (Cosmetic p : products) {
            if (p.equals(target)) {
                System.out.println("Результат: Ідентичний об'єкт знайдено!");
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Результат: Об'єкт не знайдено.");
    }
}