package com.sspdev.patterns.behavioral.chainofresponsibility;

public class CorRunner {

    public static void main(String[] args) {
        var securityFilterChain = SecurityFilter.link(
                new IpCheckSecurityFilter(),
                new AuthSecurityFilter(),
                new AdminRoleSecurityFilter()
        );

        securityFilterChain.check("10.0.0.1", "USER");
        System.out.println("************************");
        securityFilterChain.check("10.0.0.5", "ADMIN");
    }
}