package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;



public class ProductBasket {
    private final Map<String, List<Product>> products = new HashMap<>();


    public void addProduct(Product product) {
        List<Product> productsWithName = products.computeIfAbsent(product.getName(), k -> new LinkedList<>());
        productsWithName.add(product);
    }


    public void print() {
        int total = 0;
        int specialCount = 0;

        for (List<Product> productsWithName : products.values()) {
            for (Product product : productsWithName) {
                System.out.println(product);
                total += product.getPrice();
                if (product.isSpecial()) {
                    specialCount++;
                }
            }
        }

        System.out.println("Итого: " + total);
        System.out.println("Специальных товаров: " + specialCount);
    }

    public List<Product> removeByName(String name) {
        List<Product> removed = products.remove(name);
        return removed != null ? removed : new LinkedList<>();
    }



}
