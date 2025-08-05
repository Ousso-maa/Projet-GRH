package com.example.grh.controller;

import com.example.grh.Util.DB;
import com.example.grh.Util.SessionManager;
import com.example.grh.model.Data;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginController {
    @FXML
    private CheckBox txtcheck;

    @FXML
    private Button txtconnecter;

    @FXML
    private PasswordField txtpassword;
    @FXML
    private TextField txtpasswordVisible;

    @FXML
    private TextField txtuser;
    DB db = new DB();

    @FXML
    private void Login() {
        String username = txtuser.getText();
        String password ;

        // Récupérer le mot de passe en fonction de l'état de la case à cocher
        if (txtcheck.isSelected()) {
            password = txtpasswordVisible.getText(); // Mot de passe en texte clair
        } else {
            password = txtpassword.getText(); // Mot de passe masqué
        }

        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Erreur", "Veuillez remplir tous les champs.");
            return;
        }

        // Vérifier les informations de connexion dans la base de données
        String sql = "SELECT id, role FROM utilisateur WHERE nom_utilisateur = ? AND password = ?";
        try {
            db.iniPrepare(sql);
            db.getPst().setString(1, username);
            db.getPst().setString(2, AdminController.PasswordHasher.hashPassword(password)); // Hacher le mot de passe
            ResultSet rs = db.executSelect();

            if (rs.next()) {
                Data.nom_utilisateur = username;
                int userId = rs.getInt("id");
                String role = rs.getString("role");

                // Stocker les informations de session
                SessionManager session = SessionManager.getInstance();
                session.setCurrentUserId(userId);
                session.setCurrentUserRole(role);
                session.setCurrentUserNomUtilisateur(username); // Stocker le nom d'utilisateur

                // Rediriger en fonction du rôle
                redirectToDashboard(role);
            } else {
                showAlert("Erreur", "Nom d'utilisateur ou mot de passe incorrect.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Erreur", "Une erreur s'est produite lors de la connexion.");
        }
    }

    private void redirectToDashboard(String role) {
        try {
            String fxmlFile;
            if (role.equals("ADMIN")) {
                fxmlFile = "/com/example/grh/view/AdminDashboardView.fxml"; // Chemin vers le fichier FXML de l'admin
            } else if (role.equals("MANAGER")) {
                fxmlFile = "/com/example/grh/view/ManagerDashboardView.fxml"; // Chemin vers le fichier FXML du manager
            } else {
                showAlert("Erreur", "Rôle non reconnu.");
                return;
            }

            // Charger la nouvelle interface
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent root = loader.load();
            Stage stage = (Stage) txtconnecter.getScene().getWindow();
            stage.setScene(new Scene(root));
            //stage.setFullScreen(true);
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de charger l'interface.");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    @FXML
    private void AfficherPassword() {
        if (txtcheck.isSelected()) {
            // Afficher le mot de passe en texte clair
            txtpasswordVisible.setText(txtpassword.getText()); // Copier le texte du PasswordField vers le TextField
            txtpasswordVisible.setVisible(true);
            txtpasswordVisible.setManaged(true);
            txtpassword.setVisible(false);
            txtpassword.setManaged(false);
        } else {
            // Masquer le mot de passe
            txtpassword.setText(txtpasswordVisible.getText()); // Copier le texte du TextField vers le PasswordField
            txtpassword.setVisible(true);
            txtpassword.setManaged(true);
            txtpasswordVisible.setVisible(false);
            txtpasswordVisible.setManaged(false);
        }
    }
}