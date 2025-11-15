package org.example.util;

import org.example.model.Item;
import org.example.model.User;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public final class FileWriter {
    public static void writeUserReport(Path path,String s ,List<User> users) throws IOException {
        String content = users.stream()
                .map(User::toString)
                .collect(Collectors.joining(System.lineSeparator()));
        String header = "Recommendations for user " + s + System.lineSeparator();
        Files.writeString(path,header+content);
    }

    private FileWriter() {}

    public static void writeReport(Path path, String userId, List<? extends Item> items) throws IOException {


        String content = items.stream()
                .map(Item::toString)
                .collect(Collectors.joining(System.lineSeparator()));

        String header = "Recommendations for user " + userId + System.lineSeparator();

        Files.writeString(path, header + content);
    }
}
