package com.amazaing;

public class Movie {
    public String title;
    public int duration;

    public Movie(String title, int duration) {
        this.title = title;
        this.duration = duration;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "title='" + this.title + '\'' +
                ", duration=" + this.duration +
                '}';
    }

    public void play() {
        System.out.println("Ahora estamos viendo: " + this.title);
    }
}
