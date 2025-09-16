/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataObjects;

import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Collections;
import java.util.List;
import java.nio.file.Files;

/**
 *
 * @author phuquoc
 */
public class FileManager {

    private final String fileName;

    public FileManager(String fileName) {
        this.fileName = fileName;
    }

    public List<String> readDataFromFile() throws java.io.IOException {
        Path p = Paths.get(fileName);
        if (!Files.exists(p)) {
            return Collections.emptyList();
        }
        return Files.readAllLines(p, StandardCharsets.UTF_8); // OK trên JDK 8
    }

    public void saveDataToFile(String data) throws java.io.IOException {
        Path p = Paths.get(fileName);
        if (p.getParent() != null) {
            Files.createDirectories(p.getParent());
        }
        byte[] bytes = (data == null ? "" : data).getBytes(StandardCharsets.UTF_8);
        Files.write(p, bytes, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }
}
