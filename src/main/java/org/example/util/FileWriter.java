package org.example.util;

import org.example.model.Item;
import org.example.model.User;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Utility class responsible for writing recommendation reports to files.
 * <p>
 * Provides methods for writing reports for users and general items.
 * The class is final and contains a private constructor to prevent instantiation.
 * </p>
 */
public final class FileWriter {

    /**
     * Writes a recommendation report for a list of {@link User} objects.
     * <p>
     * The generated file will contain:
     * <ul>
     *   <li>A header: {@code "Recommendations for user <id>"}</li>
     *   <li>Each user's string representation on a new line</li>
     * </ul>
     * </p>
     *
     * @param path  the output file path
     * @param s     the user identifier to include in the report header
     * @param users the list of users to write
     * @throws IOException if writing to the file fails
     */
    public static void writeUserReport(Path path, String s, List<User> users) throws IOException {
        String content = users.stream()
                .map(User::toString)
                .collect(Collectors.joining(System.lineSeparator()));
        String header = "Recommendations for user " + s + System.lineSeparator();
        Files.writeString(path, header + content);
    }

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private FileWriter() {}

    /**
     * Writes a recommendation report for any list of items that implement {@link Item}.
     * <p>
     * The output file consists of:
     * <ul>
     *   <li>A header: {@code "Recommendations for user <userId>"}</li>
     *   <li>Each item's {@code toString()} value on a separate line</li>
     * </ul>
     * </p>
     *
     * @param path   the output file path
     * @param userId the user identifier used in the header
     * @param items  the list of items to write (Books, Movies, Courses, etc.)
     * @throws IOException if writing to the file fails
     */
    public static void writeReport(Path path, String userId, List<? extends Item> items) throws IOException {

        String content = items.stream()
                .map(Item::toString)
                .collect(Collectors.joining(System.lineSeparator()));

        String header = "Recommendations for user " + userId + System.lineSeparator();

        Files.writeString(path, header + content);
    }
}
