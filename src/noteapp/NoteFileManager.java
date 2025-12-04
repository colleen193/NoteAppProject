package noteapp;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class NoteFileManager {

    public static String openFile(File file) throws IOException {
        return Files.readString(file.toPath(), StandardCharsets.UTF_8);
    }

    public static void saveFile(File file, String content) throws IOException {
        Path path = file.toPath();
        Files.writeString(path, content, StandardCharsets.UTF_8);
    }

    private NoteFileManager() { }
}

