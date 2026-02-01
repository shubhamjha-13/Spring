package com.loose.coupling;

// A - MySql , PostgreSQL (this one)
// B - MongoDB  (we can switch to it very easily)

public class type_a implements UserDataProvider {
    @Override
    public String getUserDetails() {
        // Access DB
        return "Type-A";
    }
}
