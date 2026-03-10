package com.example;

public class Livre {
    private String titre;
    private String auteur;
    private int pages;
    private int annee;

    public Livre(String titre, String auteur, int pages, int annee) {
        this.titre = titre;
        this.auteur = auteur;
        this.pages = pages;
        this.annee = annee;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }

    public String afficherLivre() {
        return " nous avons le livre: " + this.titre + " , ecrit par , " + getAuteur() + " , fait " + this.pages
                + " pages " + " et punlier en ," + this.annee+ " ,est de type : "+ catégorie() ;
    }
    public String catégorie(){
        if ( this.pages<100 ) {
            return "court";
            
        } else if (this.pages < 200) {
            return "Moyen";
            
        }
        return "Long";
    }

}
