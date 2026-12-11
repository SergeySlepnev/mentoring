package com.sspdev.patterns.behavioral.chainofresponsibility;

public class AuthSecurityFilter extends SecurityFilter {

    @Override
    public boolean check(String ip, String role) {
        if (role == null || role.isEmpty()) {
            System.out.println("Blocking: User is not authorized.");
            return false;
        }
        System.out.println("OK: User is authorized.");
        return checkNext(ip, role);
    }
}