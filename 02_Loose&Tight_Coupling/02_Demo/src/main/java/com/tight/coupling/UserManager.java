package com.tight.coupling;

public class UserManager {
    public String getUserInfo() {
        UserDatabase userDatabase = new UserDatabase();
        return userDatabase.getUserDetails();
    }
}
