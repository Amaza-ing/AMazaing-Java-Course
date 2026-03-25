package com.amazaing;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Main {
    static void main() {

//        CHECKED EXCEPTIONS

        String fileName = "File.txt";
        readFile(fileName);

//        UNCHECKED EXCEPTIONS

        String name = null;
        printLenght(name);

//        THROWS

        int[] numArray = null;

        try {
            printArray(numArray);
        } catch (NullPointerException e) {
            System.out.println("El array no puede ser nulo");
        }

//        TRHOWING EXCEPTIONS

        int a = 900000000;
        int b = 400000000;

        try {
            int product = multiply(a, b);
            System.out.println(product);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            System.out.println("Vamos a usar la versión con long");
            long longProduct = multiply((long) a, (long) b);
            System.out.println(longProduct);
        }

//        CREATE OUR OWN EXCEPTIONS

        try {
            int result = divide(100, 0);
            System.out.println(result);
        } catch (DivideByZeroException e) {
            System.out.println(e.getMessage());
        }


        System.out.println("El programa ha llegado aquí");
    }

    public static void readFile(String fileName) {
        try {
            FileReader reader = new FileReader(fileName);
        } catch (FileNotFoundException e) {
            System.out.println("Error reading file " + fileName);
        }
    }

    public static void printLenght(String myString) {
        try {
            System.out.println(myString.length());
        } catch (NullPointerException e) {
            System.out.println("El string no puede ser null");
        }
    }

    public static void printArray(int[] numArray) throws NullPointerException {
        for (int i = 0; i < numArray.length; i++) {
            System.out.print(numArray[i]);
        }
    }

    public static int multiply(int a, int b) {
        int product = a * b;

        if (product / a != b) {
            throw new IllegalArgumentException("El producto es demasiado grande para un int");
        }

        return product;
    }

    public static long multiply(long a, long b) {
        return a * b;
    }

    public static int divide(int a, int b) throws DivideByZeroException {
        if (b == 0) {
            throw new DivideByZeroException("No puedes dividir por cero");
        }

        return a / b;
    }
}
