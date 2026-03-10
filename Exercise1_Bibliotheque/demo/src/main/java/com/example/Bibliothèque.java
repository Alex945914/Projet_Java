package com.example;

import java.util.ArrayList;

public class Bibliothèque {
    private ArrayList<Livre> listLivres;

    public Bibliothèque() {
        this.listLivres = new ArrayList<>();

    }

    public ArrayList<Livre> getListLivres() {
        return listLivres;
    }

    public void setListLivres(ArrayList<Livre> listLivres) {
        this.listLivres = listLivres;
    }

    public void ajouterLivre(Livre livre){

        listLivres.add(livre);
    }
    public void afficherLivres(){

        String InfosLivre = " ";
        int i =0;
        while (i  <this.listLivres.size()) {

            InfosLivre = this.listLivres.get(i).afficherLivre();
            
            System.out.println(InfosLivre);
            
            i++;
            
        }
       

        // for (int i = 0; i  <this.listLivres.size()  ; i++) {

        //    InfosLivre = this.listLivres.get(i).afficherLivre();
            
        // }
        // return InfosLivre ;
        
        

    }
    public int calculerPagesTotal(){
        int totalpages = 0 ;
        for (int i = 0; i < this.listLivres.size(); i++) {

            totalpages += this.listLivres.get(i).getPages() ;
        }
        return totalpages ;
    }
    
    // public String livrePlusLong(){
        

    //     for (int i = 0; i < this.listLivres.size(); i++) {
            
    //         String pluslong = this.listLivres.get(0);
    //     }

    // }

    public String livrePlusLong(){
        int pmax = this.listLivres.get(0).getPages();
        String livreLong =this.listLivres.get(0).getTitre() ;
        for (int i = 1; i < this.listLivres.size(); i++) {
            if (pmax <this.listLivres.get(i).getPages()) {
                 
                pmax =this.listLivres.get(i).getPages();
                livreLong = this.listLivres.get(i).getTitre();
                
            } 

              

            
        }
        return  livreLong;
         

    }
}
