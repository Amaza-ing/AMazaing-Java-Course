package com.amazaing;

public class Main {
    static void main() {
        myMethod();

        String info = getInfo(300);
        System.out.println(info);

        int sumResult = sum(2, 3);
        System.out.println(sumResult);
    }

    public static void myMethod() {
        System.out.println("Dentro");
        System.out.println("Del");
        System.out.println("Método");
        System.out.println("MyMethod");
    }

    public static String getInfo(int option) {
        if (option == 1) return "Me llamo Adrián";
        else if (option == 2) return "Esto es un curso de Java desde 0";
        else return "La opción " + option + " no nos da ninguna información";
    }

    public static int sum(int num1, int num2) {
        return num1 + num2;
    }

}
