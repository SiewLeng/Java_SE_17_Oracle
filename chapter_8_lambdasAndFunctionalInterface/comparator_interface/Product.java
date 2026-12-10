package comparator_interface;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Product{
    public String name;
    public double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public static void sortingProduct_1 (List<Product> products) {
        products.sort(new ProductComparator());
        System.out.println(products);
    }

    public static void sortingProduct_2 (List<Product> products) {
        Comparator<Product> c = (Product p1, Product p2) -> {
           if (p1.name.compareTo(p2.name) != 0) {
                return p1.name.compareTo(p2.name);
            }
            // p1.name == p2.name
            if (Double.compare(p1.price, p2.price) != 0) {
                return Double.compare(p1.price, p2.price);
            }
            // p1.name == p2.name && p1.price == p2.price 
            return 0;
        };
        products.sort(c);
    }

    @Override
    public String toString() {
        return String.format("{name:%s, price:%f}", this.name, this.price);
    }

    public static void main(String[] args) {
        Product p1 = new Product("milk", 2.30);
        Product p2 = new Product("milk", 2.90);
        Product p3 = new Product("cheese", 4.30);
        Product p4 = new Product("cheese", 5.90);
        List<Product> products1 = new ArrayList<>(List.of(p1, p2, p3, p4));
        sortingProduct_1(products1);
        System.out.println(products1);
        List<Product> products2 = new ArrayList<>(List.of(p1, p2, p3, p4));
        sortingProduct_2(products2);
        System.out.println(products2);
    }
}

class ProductComparator implements Comparator<Product> {
    @Override
    public int compare(Product p1, Product p2) {
        if (p1.name.compareTo(p2.name) != 0) {
            return p1.name.compareTo(p2.name);
        }
        // p1.name == p2.name
        if (Double.compare(p1.price, p2.price) != 0) {
            return Double.compare(p1.price, p2.price);
        }
        // // p1.name == p2.name && p1.price == p2.price 
        return 0;
    }
}