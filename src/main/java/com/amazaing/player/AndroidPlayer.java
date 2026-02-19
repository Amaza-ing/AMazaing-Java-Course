package com.amazaing.player;

public class AndroidPlayer extends Player {
    public AndroidPlayer(double volume, int currentTrack) {
        super(volume, currentTrack);
    }

    @Override
    public void close() {
        System.out.println("Closing AndroidPlayer");
    }
}
