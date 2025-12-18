import java.util.Objects;

/**
 * Клас Cosmetic представляє косметичний засіб.
 * Містить інформацію про бренд, назву, тип, ціну та об'єм.
 */
public class Cosmetic {
    /** Бренд виробника */
    private String brand;
    /** Комерційна назва продукту */
    private String name;
    /** Тип засобу (наприклад, крем, парфуми) */
    private String type;
    /** Вартість одиниці товару */
    private double price;
    /** Об'єм продукту в мл */
    private int volume;

    /**
     * Конструктор для створення нового об'єкта Cosmetic.
     * * @param brand назва бренду
     * @param name назва продукту
     * @param type категорія косметики
     * @param price ціна товару
     * @param volume об'єм у мілілітрах
     */
    public Cosmetic(String brand, String name, String type, double price, int volume) {
        this.brand = brand;
        this.name = name;
        this.type = type;
        this.price = price;
        this.volume = volume;
    }

    /** @return назва бренду */
    public String getBrand() { return brand; }

    /** @return комерційна назва */
    public String getName() { return name; }

    /** @return ціна товару */
    public double getPrice() { return price; }

    /**
     * Перетворює об'єкт у рядкове представлення для виводу[cite: 41].
     * @return рядок з усіма полями об'єкта
     */
    @Override
    public String toString() {
        return String.format("Cosmetic {Brand='%s', Name='%s', Type='%s', Price=%.2f, Volume=%d}",
                brand, name, type, price, volume);
    }

    /**
     * Порівнює цей об'єкт з іншим на ідентичність усіх полів[cite: 41].
     * * @param o об'єкт для порівняння
     * @return true, якщо всі поля ідентичні; false в іншому випадку
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cosmetic cosmetic = (Cosmetic) o;
        return Double.compare(cosmetic.price, price) == 0 &&
                volume == cosmetic.volume &&
                Objects.equals(brand, cosmetic.brand) &&
                Objects.equals(name, cosmetic.name) &&
                Objects.equals(type, cosmetic.type);
    }

    /**
     * Генерує хеш-код на основі значень усіх полів.
     * @return унікальний числовий код об'єкта
     */
    @Override
    public int hashCode() {
        return Objects.hash(brand, name, type, price, volume);
    }
}