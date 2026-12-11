package com.sspdev.patterns.structural.proxy;

public class ProxyVideoService implements VideoService {

    private RealVideoService realVideoService;
    private final boolean isUserAuthorized;

    public ProxyVideoService(boolean isUserAuthorized) {
        this.isUserAuthorized = isUserAuthorized;
    }

    @Override
    public void playVideo(String videoId) {
        if (!isUserAuthorized) {
            System.out.println("Access error. Authorization required.");
            return;
        }

        if (realVideoService == null) {
            realVideoService = new RealVideoService();
        }

        System.out.println("User requested the video " + videoId);
        realVideoService.playVideo(videoId);
    }
}