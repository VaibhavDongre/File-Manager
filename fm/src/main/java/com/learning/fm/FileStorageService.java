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
import java.util.Objects;

@Service
public class FileStorageService {

    //Storage directory
    private static final String STORAGE_DIRECTORY = "E:\\";

    public void saveFile(MultipartFile fileToSave) throws IOException {

        //when user haven't selected file
        if(fileToSave == null) {
            throw new NullPointerException("Please select a file");
        }
        var targetFile = new File(STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());

        //to avoid hackers changing name to access directory
        if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
            throw new SecurityException("Unsupported filename");
        }

        //to copy the content of multipart file to target file
        Files.copy(fileToSave.getInputStream(), targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
    }

    public File getDownloadFile(String fileName) throws Exception{

        if(fileName == null) {
            throw new NullPointerException("Select a file to download");
        }

        var fileToDownload = new File(STORAGE_DIRECTORY + File.separator + fileName);

        if(!Objects.equals(fileToDownload.getParent(), STORAGE_DIRECTORY)) {
            throw new SecurityException("Unsupported filename");
        }

        if(!fileToDownload.exists()) {
            throw new FileNotFoundException("No file named: " + fileName);
        }
        return fileToDownload;
    }
}



