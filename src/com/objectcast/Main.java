package com.objectcast;

//Intinya, kita bisa lakukan casting objek, ke induknya.. ga bisa ke saudaranya.

public class Main{
    public static void main(String[] args){
        
        
        //Casting
        double angka = 5.6;
        int angkaInt = (int) angka; //Ini kan casting biasa
        System.out.println(angkaInt);

        //Objek dgn class HeroIntel
        HeroIntel  hero1 = new HeroIntel("Ucup", 80.0);
        hero1.display();

        //Up casting (Ada field dan method / atribut yang hilang)
        Hero heroUpcase = (Hero) hero1; //Ini udah berubah jadi Hero, jadi ga punya atribut type lagi
        heroUpcase.display();

        //Down Casting (Ga bisa dilakukan)

       // HeroIntel hero2 = new HeroIntel("Otong", 90);
       // HeroAgility heroCasting = (HeroAgility) hero2;

       //Kita coba, HeriIntel -> Hero -> balikin lagi ke HeroIntel (Bisa boyy)
       //Berhasil di-down casting dengan syarat type awalnya sama
       HeroIntel hero3 = (HeroIntel) heroUpcase;
       hero3.display();
    }
}