package com.amazaing;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        List<String> countries = new ArrayList<>();
        System.out.println(countries.size());
        countries.add("España");
        countries.add("Perú");
        countries.add("Colombia");
        System.out.println(countries);
        System.out.println(countries.size());
        System.out.println(countries.get(0));
        countries.set(0, "México");
        System.out.println(countries);
        countries.remove(2);
        System.out.println(countries);

        for (String country : countries) {
            System.out.println(country);
        }

        for (int i = 0; i < countries.size(); i++) {
            System.out.println(countries.get(i));
        }
    }
}
