package org.example.util;

import org.example.model.Item;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public final class FileWriter {

    private FileWriter() {}

    public static void writeReport(Path path, String userId, List<? extends Item> items) throws IOException {


        String content = items.stream()
                .map(Item::toString)
                .collect(Collectors.joining(System.lineSeparator()));

        String header = "Recommendations for user " + userId + System.lineSeparator();

        Files.writeString(path, header + content);
    }
}
