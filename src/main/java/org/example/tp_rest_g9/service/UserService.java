package org.example.tp_rest_g9.service;

import com.fasterxml.jackson.databind.util.BeanUtil;
import org.example.tp_rest_g9.model.User;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.beans.BeanProperty;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private List<User> userList;

    public UserService() {
        userList = new ArrayList<User>();
        User user1 = new User(1,  "lina", "lina@gmail.com");
        User user2 = new User(2, "hanane", "hanane@gmail.com");
        User user3 = new User(3, "saad", "saad@gmail.com");

        userList.add(user1);
        userList.add(user2);
        userList.add(user3);
    }
    public List<User> getUsers() {
        return userList;
    }

    public User getUser(int id) {
        return userList.stream().filter(user1 -> user1.getId() == id).findFirst().get();
    }

    public User addUser(User user) {
        userList.add(user);
        return user;
    }

    public String deleteUser(int id) {
        for (User user : userList) {
            if (user.getId() == id) {
                userList.remove(getUser(id));
                return "User deleted";
            }
        }
        return "user not found";
    }

    public User updateUser(int id, User user) {
        User u = getUser(id);
        BeanUtils.copyProperties(user, u);
        return u;
    }
}
