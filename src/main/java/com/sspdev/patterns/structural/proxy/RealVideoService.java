package com.sspdev.patterns.structural.proxy;

public class RealVideoService implements VideoService {

    @Override
    public void playVideo(String videoId) {
        System.out.println("Connecting to the server and downloading heavy video " + videoId);
        System.out.println("Playing video " + videoId);
    }
}