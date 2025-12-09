package com.vktech.collegelistapp;

public class College {
    private String name, location;

    public College(String n, String l){
        this.name = n;
        this.location = l;
    }

    public String getName(){
        return this.name;
    }

    public String getLocation(){
        return this.location;
    }
}