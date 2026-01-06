package com.example.excusebag.Controller;

import com.example.excusebag.Model.Excuse;
import com.example.excusebag.Services.ExcuseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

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
    public ResponseEntity<?> getExcuse(@RequestParam(required = false) String category) {
        Excuse excuse = service.getRandomExcuse(category);
        if(excuse == null){
            return ResponseEntity.badRequest().body("No Excuses found on this Category, We will try adding that soon");
        }
        return ResponseEntity.ok(excuse);
    }
    @PostMapping("/addexcuse")
    public ResponseEntity<?> addExcuse(@RequestBody Excuse excuse){
        Excuse saved = service.addExcuse(excuse);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "message", "Excuse added ! Keep Rocking buddy !",
                "excuse", saved
        ));
    }
}
