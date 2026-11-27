package services;

import models.User;

import java.util.HashMap;

public class UserService {
    private final HashMap<String, User> users = new HashMap<>();

    public void addUser(User user) {
        users.put(user.getUserName(), user);
    }

}