package plagiarism_web.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api/status")
    public String status() {
        return "Plagiarism Checker Backend is Running!";
    }
}
