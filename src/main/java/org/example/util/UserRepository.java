package org.example.util;

import org.example.model.User;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class UserRepository {

    private final List<User> users = new ArrayList<>();


    public void add(User user) {
        users.add(user);
    }


    public void addAll(Collection<User> newUsers) {
        users.addAll(newUsers);
    }


    public List<User> findAll() {
        return new ArrayList<>(users);
    }



}
