package com.amazaing;

import com.amazaing.movie.Movie;

public class Main {
    static void main() {
        Movie movie1 = new Movie("El Señor de los Anillos", 300);
        Movie movie2 = new Movie("El Señor de los Anillos", 320);

        System.out.println(movie1);
        System.out.println(movie2);
        System.out.println(movie1.equals(movie2));
        System.out.println(movie1.hashCode());
    }
}
