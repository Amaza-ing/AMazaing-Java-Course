package com.amazaing;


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


//        MATH class

        System.out.println(Math.sqrt(64));
        System.out.println((int) Math.pow(2, 5));
        System.out.println((int) 3.75);
        System.out.println((int) Math.ceil(3.75));
    }
}
