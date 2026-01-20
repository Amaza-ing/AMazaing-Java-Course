package com.amazaing;

public class Main {
    static void main() {
        int number = 10;
        int number2 = 3;

        double result = (double) number / number2;

        System.out.println(result);

        char letter = 'ñ';
        int code = (int) letter;
        System.out.println(code);

        String text = "30";
        int userAge = Integer.parseInt(text);
        System.out.println(userAge);

        String price = "19.99";
        double productPrice = Double.parseDouble(price);
        System.out.println(productPrice);

        int age = 30;
        String ageStr = String.valueOf(age);
        System.out.println(ageStr);

        String ageString = age + "";
        System.out.println(ageString);
    }
}
