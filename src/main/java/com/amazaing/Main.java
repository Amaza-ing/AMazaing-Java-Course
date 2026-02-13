package com.amazaing;


public class Main {
    static void main() {
        Movie movie1 = new Movie("Harry Potter", 120);
        Movie movie2 = new Movie("El Señor de los Anillos", 300);

        movie1.duration = 100;
        System.out.println(movie1.title + " " + movie1.duration);
        System.out.println(movie1);
        System.out.println(movie2);
        movie1.play();
        movie2.play();
    }
}
