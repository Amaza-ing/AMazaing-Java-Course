package com.amazaing;

import com.amazaing.generics.Box;
import com.amazaing.generics.NumericBox;
import com.amazaing.generics.Pair;

import java.util.Arrays;
import java.util.List;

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

        List<String> usernames = List.of("Laura", "Alex");
        List<Integer> numbers = List.of(10, 20, 30);

        printList(usernames);
        printList(numbers);

        List<Integer> integers = List.of(10, 20, 30);
        List<Double> doubles = List.of(1.5, 2.5, 3.0);

        System.out.println(sumNumbers(integers));
        System.out.println(sumNumbers(doubles));

        NumericBox<Integer> intBox = new NumericBox<>(10);
        NumericBox<Double> doubleBox = new NumericBox<>(5.5);
//        NumericBox<String> stringBox = new NumericBox<>("hola");

    }

    public static <T> void printValue(T value) {
        System.out.println(value);
    }

    public static <T> void swap(T[] array, int firstIndex, int secondIndex) {
        T temp = array[firstIndex];
        array[firstIndex] = array[secondIndex];
        array[secondIndex] = temp;
    }

    public static void printList(List<?> values) {
        for (Object value : values) {
            System.out.println(value);
        }
    }

    public static double sumNumbers(List<? extends Number> numbers) {
        double sum = 0;

        for (Number number : numbers) {
            sum += number.doubleValue();
        }

        return sum;
    }
}
