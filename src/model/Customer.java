package model;

import util.MoneyFormatter;

import static util.InputValueValidation.*;

public class Customer {
    private final String name;
    private double balance;

    public Customer(String name, double balance){
        requireNonBlank(name,"Nama customer");
        requireNonNegative(balance, "Saldo awal");
        this.name = name;
        this.balance = balance;
    }

    public String getName(){
        return name;
    }


    public double getBalance(){
        return balance;
    }


    public void reduceBalance(double amount){
        requireNonNegative(amount, "Nominal pengurangan");
        if (amount > this.balance) {
            throw new IllegalStateException("Saldo tidak mencukupi.");
        }
        this.balance -= amount;
    }

    public void showBalance() {
        System.out.printf("Saldo %s: %s%n", name, MoneyFormatter.format(balance));
    }

    public void addBalance(double amount){
        requireNonNegative(amount, "Nominal penambahan tidak boleh negatif.");
        this.balance += amount;
    }

}
