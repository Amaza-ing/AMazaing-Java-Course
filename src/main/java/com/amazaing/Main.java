package com.amazaing;

public class Main {
    static void main() {
        System.out.println("Hello World");

//      PRIMITIVE DATA TYPES

        byte myByte = 100;
        short myShort = 1000;
        int myInt = 10000;
        long myLong = 1_500_000L;
        float myFloat = 100000f;
        double myDouble = 100000;
        boolean myBoolean = false;
        char myChar = 'a';

        System.out.println("myByte: " + myByte);
        System.out.println("myShort: " + myShort);
        System.out.println("myInt: " + myInt);
        System.out.println("myLong: " + myLong);
        System.out.println("myFloat: " + myFloat);
        System.out.println("myDouble: " + myDouble);
        System.out.println("myBoolean: " + myBoolean);
        System.out.println("myChar: " + myChar);

        myInt = 99;
        System.out.println("myInt: " + myInt);

        final double PI_VALUE = 3.14;
        System.out.println("PI: " + PI_VALUE);

//        STRINGS

        String myString = "Soy un String";
        System.out.println("myString: " + myString);
    }
}
