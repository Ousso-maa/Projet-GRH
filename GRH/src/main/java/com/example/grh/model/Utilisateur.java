package com.example.grh.model;

public class Utilisateur {
    private long id;
    private String nom_utilisateur;
    private String password;
    private String role;

    public Utilisateur() {
    }

    public Utilisateur(long id, String nom_utilisateur, String password, String role) {
        this.id = id;
        this.nom_utilisateur = nom_utilisateur;
        this.password = password;
        this.role = role;
    }

    public long getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom_utilisateur() {
        return nom_utilisateur;
    }

    public void setNom_utilisateur(String nom_utilisateur) {
        this.nom_utilisateur = nom_utilisateur;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
