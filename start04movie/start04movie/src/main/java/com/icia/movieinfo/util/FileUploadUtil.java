package com.icia.movieinfo.util;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class FileUploadUtil {
    private FileUploadUtil() {
    }

    public static Path getUploadDirectory() throws IOException {
        Path directory = getApplicationDirectory().resolve("upload");
        Files.createDirectories(directory);
        return directory.toAbsolutePath().normalize();
    }

    public static Path getApplicationDirectory() {
        Path codeLocation;
        try {
            codeLocation = Paths.get(FileUploadUtil.class
                    .getProtectionDomain()
                    .getCodeSource()
                    .getLocation()
                    .toURI())
                    .toAbsolutePath()
                    .normalize();
        } catch (URISyntaxException e) {
            throw new IllegalStateException("애플리케이션 실행 위치를 확인할 수 없습니다.", e);
        }

        Path baseDirectory = codeLocation.toString()
                .toLowerCase()
                .endsWith(".jar")
                ? codeLocation.getParent()
                : Paths.get(System.getProperty("user.dir")).toAbsolutePath().normalize();
        return baseDirectory.toAbsolutePath().normalize();
    }
}
