package com.objectcast;

public class Hero {
    private String name;
    private double health;

    public Hero(String name, double health){
        this.name = name;
        this.health = health;
    }

    //getter
    public double getHealth(){
        return this.health;
    }

    public String getName(){
        return this.name;
    }

    //Setter
    public void setName(String name){
        this.name = name;
    }

    public void setHealth(double health){
        if(health > 100.0){
            this.health = 100.0;
        } else {
            this.health = health;
        }
    }

    //Method
    public void display(){
        System.out.println("Nama\t\t: " + this.name);
        System.out.println("Health\t\t: " + this.health);
    }
}
