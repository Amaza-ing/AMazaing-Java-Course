package com.amazaing;

import com.amazaing.movie.Movie;

import java.util.*;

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


        Map<String, String> linkedUsers = new LinkedHashMap<>();

        linkedUsers.put("xx001", "Adrián Maza");
        linkedUsers.put("yy002", "Beatriz López");
        linkedUsers.put("zz003", "Carlos Martín");

        System.out.println(linkedUsers);


        Map<String, String> treeUsers = new TreeMap<>();

        treeUsers.put("zz003", "Carlos Martín");
        treeUsers.put("xx001", "Adrián Maza");
        treeUsers.put("yy002", "Beatriz López");

        System.out.println(treeUsers);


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


        Map<String, Movie> movies2 = new LinkedHashMap<>();
        movies2.put("ESDLA", movie1);
        movies2.put("SW",  movie2);
        movies2.put("D", movie3);
        System.out.println(movies2);


//        SET

        Set<String> names = new HashSet<>();

        names.add("Adrián");
        names.add("Beatriz");
        names.add("Carlos");
        names.add("Adrián");

        System.out.println(names);

        Set<String> linkedNames = new LinkedHashSet<>();

        linkedNames.add("Adrián");
        linkedNames.add("Beatriz");
        linkedNames.add("Carlos");
        linkedNames.add("Adrián");

        System.out.println(linkedNames);

        Set<String> treeNames = new TreeSet<>();

        treeNames.add("Adrián");
        treeNames.add("Beatriz");
        treeNames.add("Carlos");
        treeNames.add("Adrián");

        System.out.println(treeNames);
    }
}
