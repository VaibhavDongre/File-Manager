package com.learning.fm;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FileManagerGuiController {

    private final FileStorageService fileStorageService;

    public FileManagerGuiController(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }

    // Upload page (you already had this)
    @GetMapping("/uploader")
    public String uploader() {
        return "uploader"; // maps to uploader.html (your upload form)
    }

    // File list page
    @GetMapping("/files")
    public String listFiles(Model model) {
        model.addAttribute("files", fileStorageService.getAllFiles());
        return "files"; // maps to files.html (Thymeleaf template we made)
    }
}
