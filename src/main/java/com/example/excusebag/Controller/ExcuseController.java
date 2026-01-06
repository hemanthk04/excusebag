package com.example.excusebag.Controller;

import com.example.excusebag.Model.Excuse;
import com.example.excusebag.Services.ExcuseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExcuseController {
    private final ExcuseService service;
    public ExcuseController(ExcuseService service) {
        this.service = service;
    }
    @GetMapping("/")
    public String home(){
        return "This the Home page. To try the API, use /excuse route";
    }
    @GetMapping("/excuse")
    public Excuse getExcuse() {
        return service.getRandomExcuse();
    }
}
