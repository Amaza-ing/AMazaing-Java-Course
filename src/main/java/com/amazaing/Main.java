package com.amazaing;


import com.amazaing.movie.HorrorMovie;
import com.amazaing.movie.Movie;
import com.amazaing.player.AndroidPlayer;
import com.amazaing.player.ApplePlayer;
import com.amazaing.player.Player;
import com.amazaing.player.WebPlayer;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {

//      MOVIE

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


//        PLAYER

//        Player player = new Player(0.1, 1); // No se puede instanciar una clase abstracta
//        System.out.println(player.getVolume());
//        player.showMovieInfo(movie1);
//        player.showMovieInfo(horrorMovie);

        WebPlayer webPlayer = new WebPlayer(0.2, 2);
        webPlayer.close();
        webPlayer.showMovieInfo(movie1);

        AndroidPlayer androidPlayer = new AndroidPlayer(0.3, 3);
        androidPlayer.close();
        androidPlayer.showMovieInfo(movie2);
        androidPlayer.play();
        System.out.println(androidPlayer.share(movie2));

        ApplePlayer applePlayer = new ApplePlayer(0.4, 4);
        applePlayer.close();
        applePlayer.showMovieInfo(movie3);
        applePlayer.play();
        applePlayer.increaseVolume();
        applePlayer.increaseVolume();
        applePlayer.increaseVolume();
        applePlayer.increaseVolume();
        applePlayer.increaseVolume();
        applePlayer.increaseVolume();
        applePlayer.increaseVolume();
        System.out.println(applePlayer.getVolume());
        applePlayer.mute();
        System.out.println(applePlayer.getVolume());
    }
}
