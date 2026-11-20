package services;

import models.User;
import java.util.HashMap;

public class UserService {
    private final HashMap<String, User> users = new HashMap<>();

    public void addUser(User user) {
        users.put(user.getUserName(), user);
    }

    public boolean deleteUser(String userName) {
        User removedUser = users.remove(userName);
        return removedUser != null;
    }

    public User getUserByName(String userName) {
        return users.get(userName);
    }

    public int getUserCount() {
        return users.size();
    }


}