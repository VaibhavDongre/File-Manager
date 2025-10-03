package com.learning.fm;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FileManagerGuiController {
    @GetMapping("/uploader")
    public String uploader() {
        return "uploader";
    }
}
