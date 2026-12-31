package model;

import java.util.Objects;

import static util.InputValueValidation.*;

public class Product {
    private final String name;
    private final double price;

    public Product(String name,double price){
        requireNonBlank(name,"Nama produk");
        requireNonNegative(price,"Harga produk");
        this.name = name;
        this.price = price;
    }

    public String getName(){
        return name;
    }

    public double getPrice () {
        return price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product other)) return false;
        return Double.compare(other.price, price) == 0
                && Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price);
    }
}
