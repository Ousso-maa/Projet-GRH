package com.example.grh.model;

import java.time.LocalDate;
import java.util.Date;

public class Employe {
    private long id;
    private String nom_complet;
    private String poste;
    private LocalDate date_embauche;
    private double salaire;
    private long departement_id;
    private String departement;

    public Employe() {
    }

    public Employe(long id, String nom_complet, String poste, Date date_embauche, long salaire, long departement_id, String departement) {
        this.id = id;
        this.nom_complet = nom_complet;
        this.poste = poste;
        this.date_embauche = LocalDate.parse(String.valueOf(date_embauche));
        this.salaire = salaire;
        this.departement_id = departement_id;
        this.departement = departement;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNom_complet() {
        return nom_complet;
    }

    public void setNom_complet(String nom_complet) {
        this.nom_complet = nom_complet;
    }

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public LocalDate getDate_embauche() {
        return date_embauche;
    }

    public void setDate_embauche(String date_embauche) {
        this.date_embauche = LocalDate.parse(date_embauche);
    }

    public double getSalaire() {
        return salaire;
    }

    public void setSalaire(double salaire) {
        this.salaire = salaire;
    }

    public long getDepartement_id() {
        return departement_id;
    }

    public void setDepartement_id(long departement_id) {
        this.departement_id = departement_id;
    }

    public String getDepartement() {
        return departement;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }
}
