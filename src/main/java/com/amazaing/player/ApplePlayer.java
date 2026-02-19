package com.amazaing.player;

public class ApplePlayer extends Player {
    public ApplePlayer(double volume, int currentTrack) {
        super(volume, currentTrack);
    }

    @Override
    public void close() {
        System.out.println("Closing ApplePlayer");
    }
}
