package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cart {
    private final List<Product> products = new ArrayList<>();

    public Cart() {
    }

    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Produk tidak boleh null.");
        }
        products.add(product);
    }

    public void clear() {
        products.clear();
    }

    public double calculateSubTotal() {
        double subTotal = 0;
        for (Product item : products) {
            if (item != null) {
                subTotal += item.getPrice();
            }
        }
        return subTotal;
    }
}