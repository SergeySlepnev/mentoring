package com.sspdev.patterns.behavioral.chainofresponsibility;

public class AdminRoleSecurityFilter extends SecurityFilter {

    @Override
    public boolean check(String ip, String role) {
        if (!"ADMIN".equals(role)) {
            System.out.println("Blocked: Insufficient permissions. ADMIN role required.");
            return false;
        }
        System.out.println("OK: Access granted!");
        return checkNext(ip, role);
    }
}