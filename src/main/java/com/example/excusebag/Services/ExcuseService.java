package com.example.excusebag.Services;

import com.example.excusebag.Data.ExcuseData;
import com.example.excusebag.Model.Excuse;
import com.example.excusebag.repository.ExcuseRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class ExcuseService {
    private final ExcuseRepo repo;
    private final Random random = new Random();

    public ExcuseService(ExcuseRepo repo){
        this.repo = repo;
    }

    public Excuse getRandomExcuse(String category){
        List<Excuse> excuseslist;
        if(category ==null || category.isBlank()){
            excuseslist = repo.findAll();
        } else{
            excuseslist = repo.findByCategoryIgnoreCase(category);
        }

        if(excuseslist.isEmpty()){
            return null;
        }

        return excuseslist.get(random.nextInt(excuseslist.size()));
    }
    public Excuse addExcuse(Excuse excuse){
        return repo.save(excuse);
    }
}
