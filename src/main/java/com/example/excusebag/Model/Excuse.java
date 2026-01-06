package com.example.excusebag.Model;

public class Excuse {
    private String text;
    private String category;

    public Excuse(){
        //this is for JSON Deserialization
    }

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

    public void setText(String text){
        this.text = text;
    }

    public void setCategory(String category){
        this.category = category;
    }
}
