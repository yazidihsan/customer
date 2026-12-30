package model;

import util.MoneyFormatter;

public class Customer {
    private String name;
    private double balance;

    public Customer(String name, double balance){
        this.name = name;
        this.balance = balance;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public double getBalance(){
        return balance;
    }

    public void setBalance(double balance){
        this.balance = balance;
    }

    public void reduceBalance(double amount){
        if(amount > 0){
            this.balance -= amount;
        }
    }

    public void showBalance() {
        System.out.printf("Saldo %s: %s%n", name, MoneyFormatter.format(balance));
    }

    public void addBalance(double amount){
        if(amount > 0){
            this.balance += amount;
        }
    }

}
