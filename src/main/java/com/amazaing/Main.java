package com.amazaing;

import com.amazaing.generics.Box;
import com.amazaing.generics.Pair;

import java.util.Arrays;

public class Main {
    static void main() {

//        GENÉRICOS

        Box<String> nameBox = new Box<>("Alberto");
        Box<Integer> ageBox = new Box<>(28);

        System.out.println(nameBox.getValue());
        System.out.println(ageBox.getValue());

        Pair<String, Integer> userAge = new Pair<>("Carlos", 30);

        System.out.println(userAge.getKey());
        System.out.println(userAge.getValue());

        printValue("David");
        printValue(100);
        printValue(true);

        String[] names = {"Laura", "Alex", "Maria"};
        Integer[] ages = {10, 20, 30};

        swap(names, 0, 2);
        System.out.println(Arrays.toString(names));
        swap(ages, 1, 2);
        System.out.println(Arrays.toString(ages));

    }

    public static <T> void printValue(T value) {
        System.out.println(value);
    }

    public static <T> void swap(T[] array, int firstIndex, int secondIndex) {
        T temp = array[firstIndex];
        array[firstIndex] = array[secondIndex];
        array[secondIndex] = temp;
    }
}
