package com.amazaing;

public class Main {
    static void main() {
        int number = 10;
        double doubleNumber = 10;

        System.out.println(number + 5);
        System.out.println(number - 5);
        System.out.println(number * 5);
        System.out.println(number / 3);
        System.out.println(1.1 + 1.3);
        System.out.println(doubleNumber / 3);
        System.out.println(number % 7);

        number++;
        System.out.println(number);
        System.out.println(++number);

        number--;
        System.out.println(number);
        System.out.println(--number);

        System.out.println((3 + 4) * 5);

        number = number + 5;
        System.out.println(number);

        number = 10;

        number += 5;
        System.out.println(number);
        number -= 5;
        System.out.println(number);
        number *= 5;
        System.out.println(number);
        number /= 5;
        System.out.println(number);

//        == != > < >= <=
        System.out.println(number == 10);
        System.out.println(number != 10);
        System.out.println(number > 20);
        System.out.println(number >= 10);
        System.out.println(number < 20);
        System.out.println(number < 20);
    }
}
