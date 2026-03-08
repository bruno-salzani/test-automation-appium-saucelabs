package com.bruno.mobile.data;

public class UserBuilder {

    public record UserData(String username, String password) {}

    public static UserData validUser() {
        return new UserData("bod@example.com", "10203040");
    }

    public static UserData lockedOutUser() {
        return new UserData("alice@example.com", "10203040"); // Example of locked user if available in demo app
    }
    
    public static UserData invalidUser() {
        return new UserData("wrong@user.com", "wrongpass");
    }
}
