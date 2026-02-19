package com.amazaing.player;

import com.amazaing.movie.Movie;

public abstract class Player {
    private double volume;
    private int currentTrack;

    public Player(double volume, int currentTrack) {
        this.volume = volume;
        this.currentTrack = currentTrack;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    public int getCurrentTrack() {
        return currentTrack;
    }

    public void setCurrentTrack(int currentTrack) {
        this.currentTrack = currentTrack;
    }

    public void showMovieInfo(Movie movie) {
        System.out.println("Vas a ver " + movie.getTitle());
    }

    public abstract void close();
}
