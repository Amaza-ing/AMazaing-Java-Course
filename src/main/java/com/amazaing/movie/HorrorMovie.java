package com.amazaing.movie;

public class HorrorMovie extends Movie {
    private boolean isReallyScary;

    public HorrorMovie(String title, int duration, boolean isReallyScary) {
        super(title, duration);
        this.isReallyScary = isReallyScary;
    }

    public boolean isReallyScary() {
        return isReallyScary;
    }

    public void setReallyScary(boolean reallyScary) {
        isReallyScary = reallyScary;
    }

    @Override
    public String toString() {
        return "HorrorMovie{" +
                "title=" + super.getTitle() +
                ", duration=" + super.getDuration() +
                ", isReallyScary=" + isReallyScary +
                '}';
    }

    @Override
    public void play() {
        System.out.println("Viendo una película de miedo");
    }
}
