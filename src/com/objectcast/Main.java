package com.objectcast;

public class Main{
    public static void main(String[] args){
        
        
        //Casting
        double angka = 5.6;
        int angkaInt = (int) angka; //Ini kan casting biasa
        System.out.println(angkaInt);

        Hero hero1 = new Hero("Ripan", 90.0);
        hero1.display();

        Hero hero2 = new HeroIntel("Wahyu", 100.0);
        hero2.display();

    }
}