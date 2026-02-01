package com.loose.coupling;

// A - MySql , PostgreSQL  (we can switch to it very easily)
// B - MongoDB  (this one)

public class type_b implements UserDataProvider {
    @Override
    public String getUserDetails() {
        return "Type-B";
    }
}
