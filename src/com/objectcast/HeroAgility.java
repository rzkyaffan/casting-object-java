package com.objectcast;

public class HeroAgility extends Hero {
    private String type;
    public HeroAgility(String name, double heatlh){
        super(name, heatlh);
        this.type = "Agility";
    }

    
    public void display(){
        System.out.println("Name: " + super.getName() + "\nType: " + this.type);
    }
    
}
