package com.loose.coupling;

public class LooseCouplingExample {
    public static void main(String[] args) {
        UserDataProvider first = new type_a();
        UserManager userManager = new UserManager(first);
        System.out.println(userManager.getUserInfo());

        UserDataProvider second = new type_b();
        UserManager userManager1 = new UserManager(second);
        System.out.println(userManager1.getUserInfo());
    }
}
