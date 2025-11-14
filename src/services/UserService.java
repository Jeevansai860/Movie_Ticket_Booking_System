package services;

import models.User;
import java.util.HashMap;

public class UserService {
    private HashMap<String, User> users = new HashMap<>();

    public void register(String id, String name, String email) {
        users.put(id, new User(id, name, email));
        System.out.println("User registered successfully.");
    }

    public User login(String id) {
        return users.get(id);
    }

    public boolean userExists(String id) {
        return users.containsKey(id);
    }
}