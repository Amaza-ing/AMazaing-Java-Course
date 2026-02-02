package com.amazaing;

public class Main {
    static void main() {
        String address = "Calle Falsa, 123";

        System.out.println(address);
        System.out.println(address.length());
        System.out.println(address.toUpperCase());
        System.out.println(address.toUpperCase().replace("E", "-"));

        String fruits = String.join("/", "Orange", "Apple", "Mango");
        System.out.println(fruits);

        String address2 = "Calle Falsa, 456";
        if (address2.equals(address)) System.out.println("Son la misma calle");
        else System.out.println("Son calles distintas");
    }
}
