package com.amazaing;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Main {
    static void main() {

//        STREAM API

        List<String> nameList = List.of("Alberto", "Beatriz", "Carlos");
        Stream<String> listStream = nameList.stream();

        listStream.forEach(name -> System.out.println(name));

        String[] nameArray = {"Ana", "Bertín", "Carmen"};
        Stream<String> arrayStream = Arrays.stream(nameArray);

        arrayStream.forEach(name -> System.out.println(name));

        Stream<String> nameStream = Stream.of("Alex", "Berto", "Carla");
        nameStream.forEach(name -> System.out.println(nameStream));

        List<String> upperNames = nameList.stream()
                .map(name -> name.toUpperCase())
                .toList();

        System.out.println(upperNames);

        List<Integer> numbers = List.of(10, 20, 30, 40, 50);

        List<Double> prices = numbers.stream()
                .map(number -> number * 1.21)
                .filter(number -> number < 40)
                .toList();

        System.out.println(prices);

    }
}
