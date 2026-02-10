package com.amazaing;

import java.util.Arrays;

public class Main {
    static void main() {
        String[] days = {"lunes", "martes", "miércoles", "jueves", "viernes", "sábado", "domingo"};

//        Bucle for

        for(int i = 0; i < days.length; i++) {
            System.out.println(days[i].toUpperCase());
        }


//        Bucle foreach

        for (String day : days) {
            System.out.println(day);
        }

        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        numbers[10] = 11;  // Esto no se puede hacer porque nos salimos del array

        int[] newNumbers = new int[numbers.length + 1];
        System.out.println(Arrays.toString(newNumbers));

        for (int i = 0; i < numbers.length; i++) {
            newNumbers[i] = numbers[i];
        }
        newNumbers[newNumbers.length - 1] = 11;

        System.out.println(Arrays.toString(newNumbers));
    }
}
