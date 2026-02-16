package com.amazaing;


import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    static void main() {
        Movie movie0 = new Movie();
        System.out.println(movie0);

        Movie movie1 = new Movie("Harry Potter", 120);
        Movie movie2 = new Movie("El Señor de los Anillos", 300);
        Movie movie3 = new Movie("Mad Max");

        movie1.setDuration(-100);
        System.out.println(movie1.getTitle() + " " + movie1.getDuration());
        System.out.println(movie1);
        System.out.println(movie2);
        movie1.play();
        movie2.play();
        System.out.println(movie3);
        movie3.play();

        Movie.displayAlert();

        HorrorMovie scream = new HorrorMovie("Scream", 80, false);
        System.out.println(scream);
        scream.play();

        Movie horrorMovie = new HorrorMovie("Horror", 90, true);

        List<Movie> movieList = new ArrayList<>();
        movieList.add(horrorMovie);
        movieList.add(movie1);
        movieList.add(movie2);

        System.out.println(movieList);
        for (Movie movie : movieList) {
            movie.play();
        }
    }
}
