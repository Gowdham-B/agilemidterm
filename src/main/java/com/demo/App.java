package com.demo;

public class App {

    public boolean validamount(double amount) {
        if (amount <= 0) {
            return false;
        }
        return true;
    }

    public double calculateDiscount(double amount) {
        if (amount > 1000) {
            return amount * 0.5; // 50% discount
        } else if (amount > 100) {
            return amount * 0.9; // 10% discount
        } else {
            return amount;
        }
    }

    public static void main(String[] args) {
        System.out.print("App is running...");
    }

}
