import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * Консольная демонстрация предметной области «Цветочница».
 * ООП: абстрактный базовый класс, наследование, переопределение,
 * инкапсуляция полей и полиморфный список цветов.
 */
public class FloristApp {
    public static void main(String[] args) {
        Flower rose = new Rose("Красная роза", 60, 85, 250.0, "красный");
        Flower tulip = new Tulip("Жёлтый тюльпан", 45, 70, 180.0, "жёлтый");
        Flower chrysanthemum = new Chrysanthemum("Белая хризантема", 55, 92, 210.0, "белый");
        Flower rose2 = new Rose("Розовая роза", 50, 78, 230.0, "розовый");

        List<Flower> flowers = new ArrayList<>(List.of(rose, tulip, chrysanthemum, rose2));
        Bouquet bouquet = new Bouquet("Весенний букет");
        bouquet.addFlower(rose);
        bouquet.addFlower(tulip);
        bouquet.addFlower(chrysanthemum);
        bouquet.addFlower(rose2);
        bouquet.addAccessory(new Ribbon("Атласная лента", 120.0));
        bouquet.addAccessory(new GiftWrap("Крафтовая упаковка", 160.0));

        System.out.println("=== Цветочница: каталог цветов ===");
        flowers.forEach(System.out::println);

        System.out.println("\\n=== Букет ===");
        System.out.println(bouquet);
        System.out.printf("Стоимость букета: %.2f руб.%n", bouquet.getPrice());

        bouquet.sortByFreshness();
        System.out.println("\\nЦветы в букете по уровню свежести (сначала самые свежие):");
        bouquet.getFlowers().forEach(System.out::println);

        int minStem = 48;
        int maxStem = 58;
        System.out.printf("\\nЦветы со стеблем от %d до %d см:%n", minStem, maxStem);
        List<Flower> matches = bouquet.findByStemLength(minStem, maxStem);
        if (matches.isEmpty()) {
            System.out.println("Подходящих цветов нет.");
        } else {
            matches.forEach(System.out::println);
        }

        Flower sameRose = new Rose("Красная роза", 60, 85, 250.0, "красный");
        System.out.println("\\nПроверка equals() для двух одинаково описанных роз: " + rose.equals(sameRose));
    }
}

abstract class Flower {
    private String name;
    private int stemLengthCm;
    private int freshness; // 0–100, 100 — максимально свежий
    private double price;
    private String color;

    protected Flower(String name, int stemLengthCm, int freshness, double price, String color) {
        setName(name);
        setStemLengthCm(stemLengthCm);
        setFreshness(freshness);
        setPrice(price);
        setColor(color);
    }

    public abstract String getType();

    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Название не может быть пустым");
        this.name = name;
    }

    public int getStemLengthCm() { return stemLengthCm; }
    public void setStemLengthCm(int stemLengthCm) {
        if (stemLengthCm <= 0) throw new IllegalArgumentException("Длина стебля должна быть положительной");
        this.stemLengthCm = stemLengthCm;
    }

    public int getFreshness() { return freshness; }
    public void setFreshness(int freshness) {
        if (freshness < 0 || freshness > 100) throw new IllegalArgumentException("Свежесть должна быть 0–100");
        this.freshness = freshness;
    }

    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Цена не может быть отрицательной");
        this.price = price;
    }

    public String getColor() { return color; }
    public void setColor(String color) {
        if (color == null || color.isBlank()) throw new IllegalArgumentException("Цвет не может быть пустым");
        this.color = color;
    }

    @Override
    public String toString() {
        return String.format("%s: %s, цвет=%s, стебель=%d см, свежесть=%d/100, цена=%.2f руб.",
                getType(), name, color, stemLengthCm, freshness, price);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Flower flower = (Flower) obj;
        return stemLengthCm == flower.stemLengthCm
                && freshness == flower.freshness
                && Double.compare(price, flower.price) == 0
                && Objects.equals(name, flower.name)
                && Objects.equals(color, flower.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, stemLengthCm, freshness, price, color, getClass());
    }
}

class Rose extends Flower {
    public Rose(String name, int stemLengthCm, int freshness, double price, String color) {
        super(name, stemLengthCm, freshness, price, color);
    }
    @Override public String getType() { return "Роза"; }
}

class Tulip extends Flower {
    public Tulip(String name, int stemLengthCm, int freshness, double price, String color) {
        super(name, stemLengthCm, freshness, price, color);
    }
    @Override public String getType() { return "Тюльпан"; }
}

class Chrysanthemum extends Flower {
    public Chrysanthemum(String name, int stemLengthCm, int freshness, double price, String color) {
        super(name, stemLengthCm, freshness, price, color);
    }
    @Override public String getType() { return "Хризантема"; }
}

abstract class Accessory {
    private String name;
    private double price;

    protected Accessory(String name, double price) {
        setName(name);
        setPrice(price);
    }

    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Название аксессуара не может быть пустым");
        this.name = name;
    }

    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Цена не может быть отрицательной");
        this.price = price;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return String.format("%s: %s (%.2f руб.)", getType(), name, price);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Accessory other = (Accessory) obj;
        return Double.compare(price, other.price) == 0 && Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() { return Objects.hash(name, price, getClass()); }
}

class Ribbon extends Accessory {
    public Ribbon(String name, double price) { super(name, price); }
    @Override public String getType() { return "Лента"; }
}

class GiftWrap extends Accessory {
    public GiftWrap(String name, double price) { super(name, price); }
    @Override public String getType() { return "Упаковка"; }
}

class Bouquet {
    private String name;
    private final List<Flower> flowers = new ArrayList<>();
    private final List<Accessory> accessories = new ArrayList<>();

    public Bouquet(String name) { setName(name); }

    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Название букета не может быть пустым");
        this.name = name;
    }

    public List<Flower> getFlowers() { return new ArrayList<>(flowers); }
    public List<Accessory> getAccessories() { return new ArrayList<>(accessories); }
    public void addFlower(Flower flower) { flowers.add(Objects.requireNonNull(flower)); }
    public void addAccessory(Accessory accessory) { accessories.add(Objects.requireNonNull(accessory)); }

    public double getPrice() {
        double total = 0;
        for (Flower flower : flowers) total += flower.getPrice();
        for (Accessory accessory : accessories) total += accessory.getPrice();
        return total;
    }

    public void sortByFreshness() {
        flowers.sort(Comparator.comparingInt(Flower::getFreshness).reversed());
    }

    public List<Flower> findByStemLength(int minCm, int maxCm) {
        if (minCm > maxCm) throw new IllegalArgumentException("Минимум не может быть больше максимума");
        List<Flower> result = new ArrayList<>();
        for (Flower flower : flowers) {
            if (flower.getStemLengthCm() >= minCm && flower.getStemLengthCm() <= maxCm) {
                result.add(flower);
            }
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name).append("\\nЦветы:\\n");
        flowers.forEach(f -> sb.append("  - ").append(f).append('\n'));
        sb.append("Аксессуары:\\n");
        accessories.forEach(a -> sb.append("  - ").append(a).append('\n'));
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Bouquet other)) return false;
        return Objects.equals(name, other.name)
                && Objects.equals(flowers, other.flowers)
                && Objects.equals(accessories, other.accessories);
    }

    @Override
    public int hashCode() { return Objects.hash(name, flowers, accessories); }
}
