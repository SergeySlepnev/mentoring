package com.sspdev.patterns.structural.proxy;

public class ProxyRunner {

    public static void main(String[] args) {
        var unauthorizedProxy = new ProxyVideoService(false);
        unauthorizedProxy.playVideo("Dummy.mp4");

        System.out.println("*********************************");

        var authorizedProxy = new ProxyVideoService(true);
        authorizedProxy.playVideo("Proxy_pattern.mp4");
    }
}