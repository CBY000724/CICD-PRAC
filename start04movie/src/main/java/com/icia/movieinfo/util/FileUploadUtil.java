package com.icia.movieinfo.util;

import org.springframework.boot.system.ApplicationHome;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;

public final class FileUploadUtil {
    private FileUploadUtil() {
    }

    public static Path getUploadDirectory() throws IOException {
        Path directory = getApplicationDirectory().resolve("upload");
        Files.createDirectories(directory);
        return directory.toAbsolutePath().normalize();
    }

    private static Path getApplicationDirectory() {
        File source = new ApplicationHome(FileUploadUtil.class).getSource();
        Path baseDirectory = source != null
                && source.getName().toLowerCase(Locale.ROOT).endsWith(".jar")
                ? source.toPath().getParent()
                : Paths.get(System.getProperty("user.dir"));
        return baseDirectory.toAbsolutePath().normalize();
    }
}
