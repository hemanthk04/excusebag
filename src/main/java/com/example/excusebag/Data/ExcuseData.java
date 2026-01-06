package com.example.excusebag.Data;

import com.example.excusebag.Model.Excuse;

import java.util.ArrayList;
import java.util.List;

public class ExcuseData {
    public static final List<Excuse> Excuses = new ArrayList<>(List.of(
            new Excuse("My internet stopped working", "tech"),
            new Excuse("Power cut in my area", "life"),
            new Excuse("My alarm didn’t ring", "work"),
            new Excuse("Server was down unexpectedly", "tech"),
            new Excuse("Had a family emergency", "personal")
    ));
}
