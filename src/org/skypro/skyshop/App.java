package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.search.BestResultNotFound;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;
import java.util.List;
import org.skypro.skyshop.product.Product;


public class App {
    public static void main(String[] args) {
        // 1. Корзина
        ProductBasket basket = new ProductBasket();

        basket.addProduct(new SimpleProduct("Яблоко", 100));
        basket.addProduct(new SimpleProduct("Банан", 150));
        basket.addProduct(new DiscountedProduct("Ноутбук", 1000, 20));
        basket.addProduct(new FixPriceProduct("Мышка"));
        basket.print();

        System.out.println();

        // 2. Движок поиска
        SearchEngine searchEngine = new SearchEngine();

        // 3. Товары в поисковый движок
        searchEngine.add(new SimpleProduct("Яблоко", 100));
        searchEngine.add(new SimpleProduct("Банан", 150));
        searchEngine.add(new DiscountedProduct("Ноутбук", 1000, 20));
        searchEngine.add(new FixPriceProduct("Мышка"));

        // 4. Статьи в поисковый движок
        searchEngine.add(new Article("Как выбрать ноутбук",
                "Ноутбук — важная покупка. Рассказываем, на что смотреть при выборе."));
        searchEngine.add(new Article("Польза яблок",
                "Яблоко — источник витаминов. Один плод в день творит чудеса."));

        // 5. Демонстрация поиска
        System.out.println("Поиск: 'ноутбук'");
        System.out.println(searchEngine.search("ноут").values());

        System.out.println("\nПоиск: 'яблоко'");
        System.out.println(searchEngine.search("яблоко").values());

        System.out.println("\nПоиск: 'банан'");
        System.out.println(searchEngine.search("банан").values());

        System.out.println("\nПоиск: 'чайник' (ничего не найдётся)");
        System.out.println(searchEngine.search("чайник").values());

        // 6. Демонстрация проверок данных (намеренно невалидные объекты)
        System.out.println("\n=== Проверки данных ===");

        try {
            new SimpleProduct("   ", 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            new FixPriceProduct(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            new SimpleProduct("Молоко", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            new DiscountedProduct("Телефон", -500, 20);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            new DiscountedProduct("Телефон", 500, 150);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // 7. Демонстрация поиска лучшего результата
        System.out.println("\n=== Поиск лучшего результата ===");

        try {
            Searchable best = searchEngine.findBest("ноутбук");
            System.out.println("Лучший результат для 'ноутбук': " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            Searchable best = searchEngine.findBest("чайник");
            System.out.println("Лучший результат для 'чайник': " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // 8. Демонстрация удаления продуктов из корзины
        System.out.println("\n=== Удаление продуктов ===");

        List<Product> removed = basket.removeByName("Яблоко");
        System.out.println("Удалённые продукты: " + removed);
        basket.print();

        List<Product> removedAgain = basket.removeByName("Ананас");
        if (removedAgain.isEmpty()) {
            System.out.println("Список пуст");
        }
        basket.print();


    }
}
