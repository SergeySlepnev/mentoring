package com.sspdev.patterns.behavioral.chainofresponsibility;

public abstract class SecurityFilter {

    protected SecurityFilter next;

    public static SecurityFilter link(SecurityFilter first, SecurityFilter... chain) {
        SecurityFilter head = first;
        for (SecurityFilter nextInChain : chain) {
            head.next = nextInChain;
            head = nextInChain;
        }
        return first;
    }

    public abstract boolean check(String ip, String role);

    protected boolean checkNext(String ip, String role) {
        if (next == null) {
            return true;
        }
        return next.check(ip, role);
    }
}