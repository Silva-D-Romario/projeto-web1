package com.projetowebI.services.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;

@Service
public class FileStorageService {
    private final Path fileStorageLocation;
    private final String publicBaseUrl;

    public FileStorageService(
            @Value("${file.upload-dir}") String uploadDir,
            @Value("${app.public-base-url}") String publicBaseUrl) throws IOException {
        this.fileStorageLocation = resolveUploadDir(uploadDir);
        this.publicBaseUrl = publicBaseUrl.replaceAll("/$", "");
        Files.createDirectories(fileStorageLocation);
    }

    private Path resolveUploadDir(String uploadDir) {
        Path configuredPath = Paths.get(uploadDir);
        if (configuredPath.isAbsolute()) {
            return configuredPath.toAbsolutePath().normalize();
        }

        Path currentDir = Paths.get(System.getProperty("user.dir")).toAbsolutePath().normalize();

        if (Files.exists(currentDir.resolve("pom.xml")) && Files.exists(currentDir.resolve("src"))) {
            return currentDir.resolve(configuredPath).normalize();
        }

        if (Files.exists(currentDir.resolve("back").resolve("pom.xml"))
                && Files.exists(currentDir.resolve("back").resolve("src"))) {
            return currentDir.resolve("back").resolve(configuredPath).normalize();
        }

        return currentDir.resolve(configuredPath).normalize();
    }

    public String storeFile(MultipartFile file, String fileName) throws IOException {
        Files.createDirectories(fileStorageLocation);
        Path targetLocation = fileStorageLocation.resolve(fileName);
        Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

        return getPublicUrl(fileName);
    }

    public String getPublicUrl(String fileName) {
        return publicBaseUrl + "/arquivos/download/" + fileName;
    }

    public Path getFilePath(String fileUrl) {
        String nomeArquivo = fileUrl.substring(fileUrl.lastIndexOf("/") + 1);
        return fileStorageLocation.resolve(nomeArquivo).normalize();
    }
}
