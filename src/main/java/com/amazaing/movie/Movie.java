package com.amazaing.movie;

import java.util.Objects;

public class Movie {
    private String title;
    private int duration;
    private static final String MESSAGE = "Es ilegal piratear esta película";

    public Movie() {}

    public Movie(String title, int duration) {
        this.title = title;
        this.duration = duration;
    }

    public Movie(String title) {
        this.title = title;
        this.duration = 100;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.length() == 0) {
            System.out.println("El título no puede estar vacío");
            return;
        }

        this.title = title;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        if (duration < 0) {
            System.out.println("La duración debe ser positivo");
            return;
        }

        this.duration = duration;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "title='" + this.title + '\'' +
                ", duration=" + this.duration +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Movie movie = (Movie) o;
        return Objects.equals(title, movie.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, duration);
    }

    public void play() {
        System.out.println("Ahora estamos viendo: " + this.title);
    }

    public static void displayAlert() {
        System.out.println(MESSAGE);
    }
}
