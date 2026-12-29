package model;

public class Product {
    private String name;
    private double price;

    public Product(String name,double price){
        this.name = name;
        this.price = price;
    }

    public String getName(){
        return name;
    }

    public void setName ( String name ) {
        this.name = name;
    }


    public double getPrice () {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Harga produk tidak boleh negatif.");
        }
        this.price = price;
    }


}
