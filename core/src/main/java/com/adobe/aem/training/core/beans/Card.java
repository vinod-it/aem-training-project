package com.adobe.aem.training.core.beans;

import java.util.List;

public class Card {

    private String fullname;

    private String image;

    private String description;

    private List<String> fooditems;


    public Card(String fullname, String image, String description, List<String> fooditems) {
        this.fullname = fullname;
        this.image = image;
        this.description = description;
        this.fooditems = fooditems;
    }

    public Card(String image, String fullname, String description){
        this.fullname = fullname;
        this.image = image;
        this.description = description;

    }

    public String getFullname() {
        return fullname;
    }

    public String getImage() {
        return image;
    }

    public String getDescription() {
        return description;
    }


    public List<String> getFooditems(){ return  fooditems; }
}
