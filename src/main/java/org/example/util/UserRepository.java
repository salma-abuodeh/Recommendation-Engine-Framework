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

    public List<User> filterByNameStartsWith(String prefix) {
        return users.stream()
                .filter(u -> u.getName().toLowerCase().startsWith(prefix.toLowerCase()))
                .collect(Collectors.toList());
    }



    public List<User> filterByPreferredGenre(String genre) {
        return users.stream()
                .filter(u -> u.getPreferredGenres().contains(genre))
                .collect(Collectors.toList());
    }


    public List<User> filterByMinRating(double minRating) {
        return users.stream()
                .filter(u -> u.getMinRating() >= minRating)
                .collect(Collectors.toList());
    }


    public User findById(String id) {
        return users.stream()
                .filter(u -> u.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

}
