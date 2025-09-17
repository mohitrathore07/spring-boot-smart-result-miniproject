package com.example.__smartresult_mini_project.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class PageController {
    @RequestMapping
    public String index() {
        System.out.println("home");
        return "index";
    }
}
