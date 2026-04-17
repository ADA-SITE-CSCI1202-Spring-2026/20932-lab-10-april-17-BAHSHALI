package taska;
import java.util.*;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {

        List<Product> list = new ArrayList<>();

        list.add(new Product("Laptop", 1200, true));
        list.add(new Product("Mouse", 25, true));
        list.add(new Product("Keyboard", 45, false));
        list.add(new Product("Headphones", 30, true));
        list.add(new Product("Monitor", 200, true));

        Predicate<Product> isAffordable = p -> p.getPrice() < 50 && p.isInStock();

        list.removeIf(p -> !isAffordable.test(p));

        list.forEach(System.out::println);
    }
}