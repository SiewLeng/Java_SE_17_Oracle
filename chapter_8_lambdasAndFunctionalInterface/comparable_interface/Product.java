package comparable_interface;

import java.util.ArrayList;
import java.util.List;

public class Product implements Comparable<Product> {
    public String name;
    public double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
    
    @Override
    public int compareTo(Product otherProduct) {
         if (this.name.compareTo(otherProduct.name) != 0) {
            return this.name.compareTo(otherProduct.name);
        }
        // p1.name == p2.name
        if (Double.compare(this.price, otherProduct.price) != 0) {
            return Double.compare(this.price, otherProduct.price);
        }
        // // p1.name == p2.name && p1.price == p2.price 
        return 0;
    }

    @Override
    public String toString() {
        return String.format("{name:%s, price:%f}", this.name, this.price);
    }

    public static void sortingProduct (List<Product> products) {
        products.sort(null);
    }

     public static void main(String[] args) {
        Product p1 = new Product("milk", 2.30);
        Product p2 = new Product("milk", 2.90);
        Product p3 = new Product("cheese", 4.30);
        Product p4 = new Product("cheese", 5.90);
        List<Product> products = new ArrayList<>(List.of(p1, p2, p3, p4));
        sortingProduct(products);
        System.err.println(products);
    }

    
}
