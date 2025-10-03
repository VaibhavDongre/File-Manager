package com.learning.fm;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Objects;

//@Service
//public class FileStorageService {
//
//    //Storage directory
//    private static final String STORAGE_DIRECTORY = "E:\\";
//
//    public void saveFile(MultipartFile fileToSave) throws IOException {
//
//        //when user haven't selected file
//        if(fileToSave == null) {
//            throw new NullPointerException("Please select a file");
//        }
//        var targetFile = new File(STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
//
//        //to avoid hackers changing name to access directory
//        if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
//            throw new SecurityException("Unsupported filename");
//        }
//
//        //to copy the content of multipart file to target file
//        Files.copy(fileToSave.getInputStream(), targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
//    }
//
//    public File getDownloadFile(String fileName) throws Exception{
//
//        if(fileName == null) {
//            throw new NullPointerException("Select a file to download");
//        }
//
//        var fileToDownload = new File(STORAGE_DIRECTORY + File.separator + fileName);
//
//        if(!Objects.equals(fileToDownload.getParent(), STORAGE_DIRECTORY)) {
//            throw new SecurityException("Unsupported filename");
//        }
//
//        if(!fileToDownload.exists()) {
//            throw new FileNotFoundException("No file named: " + fileName);
//        }
//        return fileToDownload;
//    }
//
//    public List<FileInfo> getAllFiles() {
//        File directory = new File(STORAGE_DIRECTORY);
//
//        if (!directory.exists() || !directory.isDirectory()) {
//            return List.of();
//        }
//
//        File[] files = directory.listFiles(File::isFile);
//        if (files == null) {
//            return List.of();
//        }
//
//        return Arrays.stream(files)
//                .map(file -> new FileInfo(
//                        file.getName(),
//                        file.length(),
//                        new Date(file.lastModified())
//                ))
//                .toList();
//    }
//
//}

@Service
public class FileStorageService {

    // Storage directory (normalized once)
    private static final Path STORAGE_DIRECTORY = Paths.get("E:\\").toAbsolutePath().normalize();

    public void saveFile(MultipartFile fileToSave) throws IOException {
        if (fileToSave == null) {
            throw new NullPointerException("Please select a file");
        }

        // Resolve path safely
        Path targetPath = STORAGE_DIRECTORY.resolve(fileToSave.getOriginalFilename()).normalize();

        // Security check: file must stay inside STORAGE_DIRECTORY
        if (!targetPath.getParent().equals(STORAGE_DIRECTORY)) {
            throw new SecurityException("Unsupported filename");
        }

        Files.copy(fileToSave.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);
    }

    public File getDownloadFile(String fileName) throws Exception {
        if (fileName == null) {
            throw new NullPointerException("Select a file to download");
        }

        Path targetPath = STORAGE_DIRECTORY.resolve(fileName).normalize();

        if (!targetPath.getParent().equals(STORAGE_DIRECTORY)) {
            throw new SecurityException("Unsupported filename");
        }

        File fileToDownload = targetPath.toFile();

        if (!fileToDownload.exists()) {
            throw new FileNotFoundException("No file named: " + fileName);
        }

        return fileToDownload;
    }

    public List<FileInfo> getAllFiles() {
        File directory = STORAGE_DIRECTORY.toFile();

        if (!directory.exists() || !directory.isDirectory()) {
            return List.of();
        }

        File[] files = directory.listFiles(File::isFile);
        if (files == null) {
            return List.of();
        }

        return Arrays.stream(files)
                .map(file -> new FileInfo(
                        file.getName(),
                        file.length(),
                        new Date(file.lastModified())
                ))
                .toList();
    }
}



