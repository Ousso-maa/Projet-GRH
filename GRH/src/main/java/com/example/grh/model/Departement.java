package com.example.grh.model;

public class Departement {
    private long id;
    private String nom;
    private String responsable_id;
    private String responsable;

    public Departement() {
    }

    public Departement(long id, String nom, String responsable_id, String responsable) {
        this.id = id;
        this.nom = nom;
        this.responsable_id = responsable_id;
        this.responsable = responsable;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getResponsable_id() {
        return responsable_id;
    }

    public void setResponsable_id(String responsable_id) {
        this.responsable_id = responsable_id;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }
}
