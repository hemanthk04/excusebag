package com.example.excusebag.Model;

public class Excuse {
    private String text;
    private String category;

    public Excuse(String text, String category){
        this.text = text;
        this.category = category;
    }

    public String getText(){
        return text;
    }

    public String getCategory(){
        return category;
    }
}
