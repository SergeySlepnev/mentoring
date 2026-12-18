package com.sspdev.patterns.behavioral.chainofresponsibility;

/**
 * Реализация паттерна "Цепочка ответственности" (Chain of responsibility)
 * в виде цепочки вызовов фильтров, проверяющих последовательно условия:
 * - переданный IP не состоит в чёрном списке;
 * - пользователь, выполняющий запрос, авторизован;
 * - пользователь обладает правами администратора.
 */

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