package model;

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


}
