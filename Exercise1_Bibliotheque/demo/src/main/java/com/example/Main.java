package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        Auteur auteur1 = new Auteur("Alex", 25);
        Auteur auteur2 = new Auteur("Bruno", 29);
        Auteur auteur3 = new Auteur("Kemoue", 35);

        Livre l1 = new Livre("Balafon","Alex" , 400, 2018) ;
        Livre l2 = new Livre("Une saison blanche et seche","Bruno" , 1000, 2023) ;
        Livre l3 = new Livre("Un mari et deux femmes","Kemoue" , 100, 1999) ;

        Bibliothèque b = new Bibliothèque() ;

        b.ajouterLivre(l1);
        b.ajouterLivre(l2);
        b.ajouterLivre(l3);

    // b.afficherLivres();
       b.afficherLivres();
       System.out.println( " la somme des pages des livres est de : "+b.calculerPagesTotal() +" et le livre le plus long est : " + b.livrePlusLong() );
       





        
        


    }
}