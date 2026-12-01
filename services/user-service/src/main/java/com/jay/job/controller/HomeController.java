package com.jay.job.controller;

import com.jay.job.domain.UserRole;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping
    public  String HomeController() {
        return "Job portal user service";
    }
}
