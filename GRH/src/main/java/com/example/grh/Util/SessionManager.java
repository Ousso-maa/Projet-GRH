package com.example.grh.Util;

public class SessionManager {
    // Instance unique de SessionManager (singleton)
    private static final SessionManager instance = new SessionManager();

    // Données de session
    private int currentUserId; // ID de l'utilisateur connecté
    private String currentUserRole; // Rôle de l'utilisateur connecté
    private String currentUserNomUtilisateur; // Nom d'utilisateur de l'utilisateur connecté

    // Constructeur privé pour empêcher l'instanciation directe
    private SessionManager() {}

    // Méthode pour obtenir l'instance unique de SessionManager
    public static SessionManager getInstance() {

        return instance;
    }

    // Getters et setters pour l'ID de l'utilisateur
    public int getCurrentUserId() {

        return currentUserId;
    }
    public void Deconnexion() {
        currentUserId = -1;
    }

    public void setCurrentUserId(int currentUserId) {

        this.currentUserId = currentUserId;
    }

    // Getters et setters pour le rôle de l'utilisateur
    public String getCurrentUserRole() {

        return currentUserRole;
    }

    public void setCurrentUserRole(String currentUserRole) {

        this.currentUserRole = currentUserRole;
    }

    // Getters et setters pour le nom d'utilisateur
    public String getCurrentUserNomUtilisateur() {

        return currentUserNomUtilisateur;
    }

    public void setCurrentUserNomUtilisateur(String currentUserNomUtilisateur) {
        this.currentUserNomUtilisateur = currentUserNomUtilisateur;
    }

    // Méthode pour effacer les données de session (déconnexion)
    public void clearSession() {
        this.currentUserId = 0;
        this.currentUserRole = null;
        this.currentUserNomUtilisateur = null;
    }
}