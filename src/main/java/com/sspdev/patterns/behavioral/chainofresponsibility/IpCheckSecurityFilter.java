package com.sspdev.patterns.behavioral.chainofresponsibility;

public class IpCheckSecurityFilter extends SecurityFilter {

    @Override
    public boolean check(String ip, String role) {
        if ("192.168.0.66".equals(ip)) {
            System.out.println("Blocking: IP " + ip + " is in a black list.");
            return false;
        }
        System.out.println("OK: IP checked.");
        return checkNext(ip, role);
    }
}