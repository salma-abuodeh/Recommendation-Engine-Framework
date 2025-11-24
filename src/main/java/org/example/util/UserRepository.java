package org.example.util;

import org.example.model.User;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Repository class responsible for storing and querying {@link User} objects.
 * <p>
 * This class provides methods to:
 * <ul>
 *     <li>Add single or multiple users</li>
 *     <li>Retrieve all users</li>
 *     <li>Filter users by name prefix</li>
 *     <li>Filter users by preferred genre</li>
 *     <li>Filter users by minimum accepted rating</li>
 *     <li>Find a specific user by ID</li>
 * </ul>
 * </p>
 */
public class UserRepository {

    /**
     * Internal list that stores all user objects.
     */
    private final List<User> users = new ArrayList<>();

    /**
     * Adds a single {@link User} to the repository.
     *
     * @param user the user to add
     */
    public void add(User user) {
        users.add(user);
    }

    /**
     * Adds a collection of {@link User} objects to the repository.
     *
     * @param newUsers the collection of users to add
     */
    public void addAll(Collection<User> newUsers) {
        users.addAll(newUsers);
    }

    /**
     * Retrieves all users stored in the repository.
     * <p>
     * A new list is returned to prevent modification of internal storage.
     * </p>
     *
     * @return a list containing all users
     */
    public List<User> findAll() {
        return new ArrayList<>(users);
    }

    /**
     * Filters users whose names start with the specified prefix.
     * Case-insensitive matching is applied.
     *
     * @param prefix the starting characters to match
     * @return a list of users whose names start with the given prefix
     */
    public List<User> filterByNameStartsWith(String prefix) {
        return users.stream()
                .filter(u -> u.getName().toLowerCase().startsWith(prefix.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Filters users based on whether they have a preferred genre.
     *
     * @param genre the genre to look for
     * @return a list of users who prefer the specified genre
     */
    public List<User> filterByPreferredGenre(String genre) {
        return users.stream()
                .filter(u -> u.getPreferredGenres().contains(genre))
                .collect(Collectors.toList());
    }

    /**
     * Filters users whose minimum rating requirement is greater than or equal to
     * the specified value.
     *
     * @param minRating the minimum rating threshold
     * @return a list of users meeting the rating condition
     */
    public List<User> filterByMinRating(double minRating) {
        return users.stream()
                .filter(u -> u.getMinRating() >= minRating)
                .collect(Collectors.toList());
    }

    /**
     * Finds a user by ID.
     * <p>
     * The lookup is case-insensitive. If no user is found,
     * this method returns {@code null}.
     * </p>
     *
     * @param id the user's ID to search for
     * @return the matching user or {@code null} if not found
     */
    public User findById(String id) {
        return users.stream()
                .filter(u -> u.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

}
