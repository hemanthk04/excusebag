package com.example.excusebag.Services;

import com.example.excusebag.Data.ExcuseData;
import com.example.excusebag.Model.Excuse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class ExcuseService {
    private final Random random = new Random();
    public Excuse getRandomExcuse(){
        List<Excuse> excuses = ExcuseData.Excuses;
        int index = random.nextInt(excuses.size());
        return excuses.get(index);
    }
}
