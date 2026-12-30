package model;

import util.MoneyFormatter;

public class Customer {
    private String name;
    private double balance;

    public Customer(String name, double balance){
        validateName(name);
        validateNonNegative(balance, "Saldo awal tidak boleh negatif.");
        this.name = name;
        this.balance = balance;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        validateName(name);
        this.name = name;
    }

    public double getBalance(){
        return balance;
    }

    public void setBalance(double balance){
        validateNonNegative(balance, "Saldo tidak boleh negatif.");
        this.balance = balance;
    }

    public void reduceBalance(double amount){
        validateNonNegative(amount, "Nominal pengurangan tidak boleh negatif.");
        if (amount > this.balance) {
            throw new IllegalStateException("Saldo tidak mencukupi.");
        }
        this.balance -= amount;
    }

    public void showBalance() {
        System.out.printf("Saldo %s: %s%n", name, MoneyFormatter.format(balance));
    }

    public void addBalance(double amount){
        validateNonNegative(amount, "Nominal penambahan tidak boleh negatif.");
        this.balance += amount;
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama customer tidak boleh kosong.");
        }
    }

    private void validateNonNegative(double value, String message) {
        if (Double.isNaN(value) || Double.isInfinite(value) || value < 0) {
            throw new IllegalArgumentException(message);
        }
    }

}
