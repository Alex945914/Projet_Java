package com.example;

public class Auteur {
    private String nom;
    private int age ;


    public Auteur(String nom , int age){
        this.nom = nom;
        this.age = age;

    }


    public String getNom() {
        return nom;
    }


    public void setNom(String nom) {
        this.nom = nom;
    }


    public int getAge() {
        return age;
    }


    public void setAge(int age) {
        this.age = age;
    } 

    public String presentation(){
        return " l'auteur s'appelle : "+ this.nom+ "et a " + this.age + " ans" ;
    }
    

    
}
