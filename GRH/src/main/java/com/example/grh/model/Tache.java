package com.example.grh.model;

import java.time.LocalDate;

public class Tache {
    private long id;
    private String titre;
    private String description;
    private LocalDate date_limite;
    private String etat;
    private long employe_id;
    private String employe;

    public Tache() {
    }

    public Tache(long id, String titre, String description, LocalDate date_limite, String etat, long employe_id, String employe) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.date_limite = date_limite;
        this.etat = etat;
        this.employe_id = employe_id;
        this.employe = employe;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate_limite() {
        return date_limite;
    }

    public void setDate_limite(LocalDate date_limite) {
        this.date_limite = date_limite;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public long getEmploye_id() {
        return employe_id;
    }

    public void setEmploye_id(long employe_id) {
        this.employe_id = employe_id;
    }

    public String getEmploye() {
        return employe;
    }

    public void setEmploye(String employe) {
        this.employe = employe;
    }
}
