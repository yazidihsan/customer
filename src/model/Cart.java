
package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cart {

    private final List<CartItem> items = new ArrayList<>();

    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void addProduct(Product product, int quantity) {

        if (product == null) {
            throw new IllegalArgumentException(
                    "Produk tidak boleh null."
            );
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity harus lebih dari 0."
            );
        }

        for (CartItem item : items) {

            if (item.getProduct().equals(product)) {
                item.increaseQuantity(quantity);
                return;
            }
        }

        items.add(new CartItem(product, quantity));
    }

    public double calculateSubTotal() {

        double subTotal = 0;

        for (CartItem item : items) {
            subTotal += item.calculateTotal();
        }

        return subTotal;
    }

    public void clear() {
        items.clear();
    }
}
