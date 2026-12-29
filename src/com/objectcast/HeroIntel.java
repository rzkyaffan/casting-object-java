package com.objectcast;

public class HeroIntel extends Hero{
    private String type;
    public HeroIntel(String name, double heatlh){
        super(name, heatlh);
        this.type = "Intel";
    }

    
    public void display(){
        System.out.println("Name: " + super.getName() + "\nType: " + this.type);
    }
}
