package com.amazaing;

import com.amazaing.movie.Movie;

import java.util.HashMap;
import java.util.Map;

public class Main {
    static void main() {
        Map<String, String> users = new HashMap<>();

        users.put("xx001", "Adrián Maza");
        users.put("yy002", "Beatriz López");
        users.put("zz003", "Carlos Martín");

//        users.remove("xx001");

        System.out.println(users);

        users.forEach((key, value) -> {
            System.out.println(key + " - " + value);
        });

        Movie movie1 = new Movie("El Señor de los Anillos", 300);
        Movie movie2 = new Movie("Star Wars", 120);
        Movie movie3 = new Movie("Dune", 150);

        Map<String, Movie> movies = new HashMap<>();
        movies.put("ESDLA", movie1);
        movies.put("SW",  movie2);
        movies.put("D", movie3);

        System.out.println(movies);
        System.out.println(movies.get("ESDLA"));
        System.out.println(movies.get("ESDLA").getDuration());
    }
}
