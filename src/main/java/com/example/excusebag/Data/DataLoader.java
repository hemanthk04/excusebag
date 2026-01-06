package com.example.excusebag.Data;

import com.example.excusebag.Model.Excuse;
import com.example.excusebag.repository.ExcuseRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {
    private final ExcuseRepo repo;
    public DataLoader(ExcuseRepo repo){
        this.repo = repo;
    }

    @Override
    public void run(String... args){
        repo.save(new Excuse("My internet stopped working", "tech"));
        repo.save(new Excuse("Power cut in my area", "life"));
        repo.save(new Excuse("My alarm didn’t ring", "work"));
        repo.save(new Excuse("Server was down unexpectedly", "tech"));
    }
}
