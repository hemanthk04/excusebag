package com.example.excusebag.Services;

import com.example.excusebag.Data.ExcuseData;
import com.example.excusebag.Model.Excuse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class ExcuseService {
    private final Random random = new Random();
    public Excuse getRandomExcuse(String category){
        List<Excuse> excuseslist;
        if(category ==null || category.isBlank()){
            excuseslist = ExcuseData.Excuses;
        } else{
            excuseslist = ExcuseData.Excuses.stream().filter(excuse -> excuse.getCategory().equalsIgnoreCase(category)).collect(Collectors.toList());
        }

        if(excuseslist.isEmpty()){
            return null;
        }

        int index = random.nextInt(excuseslist.size());
        return excuseslist.get(index);
    }
    public Excuse addExcuse(Excuse excuse){
        ExcuseData.Excuses.add(excuse);
        return excuse;
    }
}
