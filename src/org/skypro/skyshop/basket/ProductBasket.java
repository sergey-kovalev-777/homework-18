package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;


public class ProductBasket {
    private final List<Product> products = new LinkedList<>();


    public void addProduct(Product product) {
        products.add(product);
    }


    public void print() {
        int total = 0;
        int specialCount = 0;

        for (Product product : products) {
            System.out.println(product);
            total += product.getPrice();
            if (product.isSpecial()) {
                specialCount++;
            }
        }

        System.out.println("Итого: " + total);
        System.out.println("Специальных товаров: " + specialCount);
    }

    public List<Product> removeByName(String name) {
        List<Product> removed = new LinkedList<>();
        Iterator<Product> iterator = products.iterator();
        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getName().equals(name)) {
                iterator.remove();
                removed.add(product);
            }
        }
        return removed;
    }


}
