package com.example.grh.controller;

import com.example.grh.Util.DB;
import com.example.grh.Util.SessionManager;
import com.example.grh.model.Data;
import com.example.grh.model.Departement;
import com.example.grh.model.Employe;
import com.example.grh.model.Tache;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.Optional;
import java.util.ResourceBundle;

public class ManagerController implements Initializable {

    DB db = new DB();
    @FXML
    private Button btnajoutemp;

    @FXML
    private Button btnajouttache;

    @FXML
    private Button btndep;

    @FXML
    private Button btnemp;

    @FXML
    private Button btnmodifemp;
    @FXML
    private Button btndeconnexion;

    @FXML
    private Button btnmodiftache;

    @FXML
    private Button btnsupemp;

    @FXML
    private Button btnsuptache;

    @FXML
    private Button btntache;

    @FXML
    private ComboBox<Employe> comboxe;

    @FXML
    private TableColumn<Tache, LocalDate> datetache;

    @FXML
    private TableColumn<Tache, String> descriptiontache;

    @FXML
    private TableColumn<Tache, String> emptache;

    @FXML
    private TableColumn<Tache, String> etattache;

    @FXML
    private AnchorPane formdep;

    @FXML
    private AnchorPane formemp;

    @FXML
    private AnchorPane formtache;

    @FXML
    private TableColumn<Departement, Long> iddep;

    @FXML
    private TableColumn<Employe, Long> idemp;

    @FXML
    private TableColumn<Tache, Long> idtache;

    @FXML
    private TableColumn<Tache, String> nomdep;

    @FXML
    private TableColumn<Employe, String> nomemp;

    @FXML
    private TableColumn<Departement, String> respdep;

    @FXML
    private TableColumn<Employe, LocalDate> tbldateEm;

    @FXML
    private TableView<Departement> tbldep;

    @FXML
    private TableView<Employe> tblemp;

    @FXML
    private TableColumn<Employe, String> tblposte;

    @FXML
    private TableColumn<Employe, Double> tblsal;
    @FXML
    private TableColumn<Employe, String> depemp;
    @FXML
    private TableView<Tache> tbltache;

    @FXML
    private TableColumn<Tache, String> titretache;

    @FXML
    private TextField txtdate;

    @FXML
    private TextField txtdatetache;

    @FXML
    private TextField txtdescription;

    @FXML
    private TextField txtetat;

    @FXML
    private TextField txtnom;

    @FXML
    private TextField txtposte;

    @FXML
    private TextField txtsal;

    @FXML
    private TextField txttitre;
    @FXML
    private Label date_time;
    @FXML
    private Label id_username;
    @FXML
    private Label nav_username;
    @FXML
    private Label top_username;

    public void swithForm(ActionEvent event) throws Exception {
        if (event.getSource() == btnemp){
            formemp.setVisible(true);
            formemp.toFront();
            formdep.setVisible(false);
            formtache.setVisible(false);
        }else if (event.getSource() == btntache){
            formemp.setVisible(false);
            formtache.setVisible(true);
            formdep.toFront();
            formdep.setVisible(false);
        }else if (event.getSource() == btndep){
            formemp.setVisible(false);
            formtache.setVisible(false);
            formdep.setVisible(true);
            formtache.toFront(); // Met le formulaire en avant
        }
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Lier les colonnes aux propriétés de la classe Employe
        idemp.setCellValueFactory(new PropertyValueFactory<>("id"));
        nomemp.setCellValueFactory(new PropertyValueFactory<>("nom_complet"));
        tblposte.setCellValueFactory(new PropertyValueFactory<>("poste"));
        tbldateEm.setCellValueFactory(new PropertyValueFactory<>("date_embauche"));
        tblsal.setCellValueFactory(new PropertyValueFactory<>("salaire"));
        depemp.setCellValueFactory(new PropertyValueFactory<>("departement"));

        // Charger les données des employés du manager
        try {
            loadEmployesDuManager();
            runTime(date_time);
            DisplayMANAGER();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        tblemp.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                // Remplir les champs avec les informations de l'employé sélectionné
                txtnom.setText(newValue.getNom_complet());
                txtposte.setText(newValue.getPoste());
                txtdate.setText(newValue.getDate_embauche().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                txtsal.setText(String.valueOf(newValue.getSalaire()));
            }
        });
        // Lier les colonnes aux propriétés de la classe Tache
        idtache.setCellValueFactory(new PropertyValueFactory<>("id"));
        titretache.setCellValueFactory(new PropertyValueFactory<>("titre"));
        descriptiontache.setCellValueFactory(new PropertyValueFactory<>("description"));
        datetache.setCellValueFactory(new PropertyValueFactory<>("date_limite"));
        etattache.setCellValueFactory(new PropertyValueFactory<>("etat"));
        emptache.setCellValueFactory(new PropertyValueFactory<>("employe"));

        // Formater la date limite
        datetache.setCellFactory(column -> new TableCell<Tache, LocalDate>() {
            private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            @Override
            protected void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                if (empty || date == null) {
                    setText(null);
                } else {
                    setText(formatter.format(date));
                }
            }
        });

        // Charger les tâches du manager
        try {
            loadEmployesInComboBox(); // Remplir le ComboBox avec les employés du département
            loadTachesDuManager();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        tbltache.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                // Remplir les champs avec les informations de l'employé sélectionné
                txttitre.setText(newValue.getTitre());
                txtdescription.setText(newValue.getDescription());
                txtdatetache.setText(newValue.getDate_limite().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                txtetat.setText(newValue.getEtat());

                // Sélectionner le département dans la ComboBox
                for (Employe emp : comboxe.getItems()) {
                    if (emp.getId() == newValue.getEmploye_id()) {
                        comboxe.getSelectionModel().select(emp);
                        break;
                    }
                }
            }
        });
        // Initialisation des colonnes pour les départements
        iddep.setCellValueFactory(new PropertyValueFactory<>("id"));
        nomdep.setCellValueFactory(new PropertyValueFactory<>("nom"));
        respdep.setCellValueFactory(new PropertyValueFactory<>("responsable_id")); // Afficher l'ID du responsable

        // Charger les départements du manager
        try {
            loadDepartementsDuManager();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void AjoutEmploye(ActionEvent event) throws SQLException {
        // Récupérer les valeurs du formulaire
        String nomComplet = txtnom.getText();
        String poste = txtposte.getText();
        String dateEmbaucheText = txtdate.getText();
        String salaireText = txtsal.getText();

        // Validation des données
        if (nomComplet.isEmpty() || poste.isEmpty() || dateEmbaucheText.isEmpty() || salaireText.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Veuillez remplir tous les champs obligatoires.");
            alert.showAndWait();
            return;
        }

        // Convertir la date en LocalDate
        LocalDate dateEmbauche;
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            dateEmbauche = LocalDate.parse(dateEmbaucheText, formatter);
        } catch (DateTimeParseException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Format de date invalide. Utilisez le format JJ/MM/AAAA.");
            alert.showAndWait();
            return;
        }

        // Convertir le salaire en double
        double salaire;
        try {
            salaire = Double.parseDouble(salaireText);
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Le salaire doit être un nombre valide.");
            alert.showAndWait();
            return;
        }

        // Récupérer l'ID du département du manager connecté
        int departementId = getDepartementIdDuManagerConnecte(); // Méthode à implémenter

        // Requête SQL pour insérer l'employé
        String sql = "INSERT INTO employes (nom_complet, poste, date_embauche, salaire, departement_id) VALUES (?, ?, ?, ?, ?)";
        db.iniPrepare(sql);
        db.getPst().setString(1, nomComplet);
        db.getPst().setString(2, poste);
        db.getPst().setDate(3, java.sql.Date.valueOf(dateEmbauche)); // Conversion en java.sql.Date
        db.getPst().setDouble(4, salaire);
        db.getPst().setLong(5, departementId); // Département du manager

        // Exécuter la requête
        int ok = db.executeMaj();
        if (ok != 0) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Succès");
            alert.setContentText("Employé ajouté avec succès !");
            alert.showAndWait();
            loadEmployesDuManager(); // Recharger la liste des employés du manager
            loadEmployesInComboBox(); // Rafraîchir le ComboBox
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("L'ajout de l'employé a échoué.");
            alert.showAndWait();
        }
    }
    public void loadEmployesDuManager() throws SQLException {
        ObservableList<Employe> employes = FXCollections.observableArrayList();
        int departementId = getDepartementIdDuManagerConnecte(); // Récupérer l'ID du département du manager

        String sql = "SELECT e.id, e.nom_complet, e.poste, e.date_embauche, e.salaire, d.nom AS departement " +
                "FROM employes e " +
                "JOIN departement d ON e.departement_id = d.id " +
                "WHERE e.departement_id = ?";
        db.iniPrepare(sql);
        db.getPst().setInt(1, departementId);
        ResultSet rs = db.executSelect();

        while (rs.next()) {
            Employe emp = new Employe();
            emp.setId(rs.getLong("id"));
            emp.setNom_complet(rs.getString("nom_complet"));
            emp.setPoste(rs.getString("poste"));
            emp.setDate_embauche(String.valueOf(rs.getDate("date_embauche").toLocalDate()));
            emp.setSalaire(rs.getDouble("salaire"));
            emp.setDepartement(rs.getString("departement"));
            employes.add(emp);
        }

        tblemp.setItems(employes); // Afficher les données dans la TableView
    }
    private int getDepartementIdDuManagerConnecte() throws SQLException {
        // Récupérer l'ID du manager connecté (depuis la session)
        int NomUtilisateur = SessionManager.getInstance().getCurrentUserId();

        // Requête SQL pour récupérer l'ID du département du manager
        String sql = "SELECT id FROM departement WHERE responsable_id = ?";
        db.iniPrepare(sql);
        db.getPst().setInt(1, NomUtilisateur);
        ResultSet rs = db.executSelect();

        if (rs.next()) {
            return rs.getInt("id"); // Retourner l'ID du département
        } else {
            throw new SQLException("Aucun département trouvé pour ce manager.");
        }
    }

    @FXML
    private void ModifierEmploye(ActionEvent event) throws SQLException {
        // Récupérer l'employé sélectionné dans la TableView
        Employe selectedEmploye = (Employe) tblemp.getSelectionModel().getSelectedItem();
        if (selectedEmploye == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Veuillez sélectionner un employé à modifier.");
            alert.showAndWait();
            return;
        }

        // Récupérer les nouvelles valeurs du formulaire
        String nomComplet = txtnom.getText();
        String poste = txtposte.getText();
        String dateEmbaucheText = txtdate.getText();
        String salaireText = txtsal.getText();

        // Validation des données
        if (nomComplet.isEmpty() || poste.isEmpty() || dateEmbaucheText.isEmpty() || salaireText.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Veuillez remplir tous les champs obligatoires.");
            alert.showAndWait();
            return;
        }

        // Convertir la date en LocalDate
        LocalDate dateEmbauche;
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            dateEmbauche = LocalDate.parse(dateEmbaucheText, formatter);
        } catch (DateTimeParseException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Format de date invalide. Utilisez le format JJ/MM/AAAA.");
            alert.showAndWait();
            return;
        }

        // Convertir le salaire en double
        double salaire;
        try {
            salaire = Double.parseDouble(salaireText);
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Le salaire doit être un nombre valide.");
            alert.showAndWait();
            return;
        }

        // Requête SQL pour mettre à jour l'employé
        String sql = "UPDATE employes SET nom_complet = ?, poste = ?, date_embauche = ?, salaire = ? WHERE id = ?";
        db.iniPrepare(sql);
        db.getPst().setString(1, nomComplet);
        db.getPst().setString(2, poste);
        db.getPst().setDate(3, java.sql.Date.valueOf(dateEmbauche)); // Conversion en java.sql.Date
        db.getPst().setDouble(4, salaire);
        db.getPst().setLong(5, selectedEmploye.getId());

        // Exécuter la mise à jour
        int ok = db.executeMaj();
        if (ok != 0) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Succès");
            alert.setContentText("Employé modifié avec succès !");
            alert.showAndWait();
            loadEmployesDuManager(); // Recharger la liste des employés du manager
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("La modification de l'employé a échoué.");
            alert.showAndWait();
        }
    }
    @FXML
    private void SupprimerEmploye(ActionEvent event) throws SQLException {
        // Récupérer l'employé sélectionné dans la TableView
        Employe selectedEmploye = (Employe) tblemp.getSelectionModel().getSelectedItem();
        if (selectedEmploye == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Veuillez sélectionner un employé à supprimer.");
            alert.showAndWait();
            return;
        }

        // Confirmer la suppression
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Confirmation");
        confirmAlert.setContentText("Êtes-vous sûr de vouloir supprimer cet employé ?");
        Optional<ButtonType> result = confirmAlert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            // Requête SQL pour supprimer l'employé
            String sql = "DELETE FROM employes WHERE id = ?";
            db.iniPrepare(sql);
            db.getPst().setLong(1, selectedEmploye.getId());

            // Exécuter la suppression
            int ok = db.executeMaj();
            if (ok != 0) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Succès");
                alert.setContentText("Employé supprimé avec succès !");
                alert.showAndWait();
                loadEmployesDuManager(); // Recharger la liste des employés du manager
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setContentText("La suppression de l'employé a échoué.");
                alert.showAndWait();
            }
        }
    }
    @FXML
    private void AjoutTache(ActionEvent event) throws SQLException {
        // Récupérer les valeurs du formulaire
        String titre = txttitre.getText();
        String description = txtdescription.getText();
        String dateLimiteText = txtdatetache.getText();
        String etat = txtetat.getText();
        Employe selectedEmploye = (Employe) comboxe.getSelectionModel().getSelectedItem();

        // Validation des données
        if (titre.isEmpty() || description.isEmpty() || dateLimiteText.isEmpty() || etat.isEmpty() || selectedEmploye == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Veuillez remplir tous les champs obligatoires.");
            alert.showAndWait();
            return;
        }

        // Convertir la date limite en LocalDate
        LocalDate dateLimite;
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            dateLimite = LocalDate.parse(dateLimiteText, formatter);
        } catch (DateTimeParseException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Format de date invalide. Utilisez le format JJ/MM/AAAA.");
            alert.showAndWait();
            return;
        }

        // Requête SQL pour insérer la tâche
        String sql = "INSERT INTO tache (titre, description, date_limite, etat, employe_id) VALUES (?, ?, ?, ?, ?)";
        db.iniPrepare(sql);
        db.getPst().setString(1, titre);
        db.getPst().setString(2, description);
        db.getPst().setDate(3, java.sql.Date.valueOf(dateLimite)); // Conversion en java.sql.Date
        db.getPst().setString(4, etat);
        db.getPst().setLong(5, selectedEmploye.getId());

        // Exécuter la requête
        int ok = db.executeMaj();
        if (ok != 0) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Succès");
            alert.setContentText("Tâche ajoutée avec succès !");
            alert.showAndWait();
            loadTachesDuManager(); // Recharger la liste des tâches du manager
            loadEmployesInComboBox();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("L'ajout de la tâche a échoué.");
            alert.showAndWait();
        }
    }
    public void loadTachesDuManager() throws SQLException {
        ObservableList<Tache> taches = FXCollections.observableArrayList();
        int departementId = getDepartementIdDuManagerConnecte(); // Récupérer l'ID du département du manager

        String sql = "SELECT t.id, t.titre, t.description, t.date_limite, t.etat, e.nom_complet AS employe " +
                "FROM tache t " +
                "JOIN employes e ON t.employe_id = e.id " +
                "WHERE e.departement_id = ?";
        db.iniPrepare(sql);
        db.getPst().setInt(1, departementId);
        ResultSet rs = db.executSelect();

        while (rs.next()) {
            Tache tache = new Tache();
            tache.setId(rs.getInt("id"));
            tache.setTitre(rs.getString("titre"));
            tache.setDescription(rs.getString("description"));
            tache.setDate_limite(rs.getDate("date_limite").toLocalDate());
            tache.setEtat(rs.getString("etat"));
            tache.setEmploye(rs.getString("employe"));
            taches.add(tache);
        }
        tbltache.setItems(taches); // Afficher les données dans la TableView
    }
    public void loadEmployesInComboBox() throws SQLException {
        ObservableList<Employe> employes = FXCollections.observableArrayList();
        int departementId = getDepartementIdDuManagerConnecte(); // Récupérer l'ID du département du manager

        String sql = "SELECT id, nom_complet FROM employes WHERE departement_id = ?";
        db.iniPrepare(sql);
        db.getPst().setInt(1, departementId);
        ResultSet rs = db.executSelect();

        while (rs.next()) {
            Employe emp = new Employe();
            emp.setId(rs.getInt("id"));
            emp.setNom_complet(rs.getString("nom_complet"));
            employes.add(emp);
        }

        comboxe.setItems(employes); // Remplir le ComboBox

        // Afficher le nom de l'employé dans le ComboBox
        comboxe.setConverter(new StringConverter<Employe>() {
            @Override
            public String toString(Employe employe) {
                return employe != null ? employe.getNom_complet() : "";
            }

            @Override
            public Employe fromString(String string) {
                return comboxe.getItems().stream()
                        .filter(emp -> emp.getNom_complet().equals(string))
                        .findFirst()
                        .orElse(null);
            }
        });
    }
    @FXML
    private void ModifierTache(ActionEvent event) throws SQLException {
        // Récupérer la tâche sélectionnée dans la TableView
        Tache selectedTache = (Tache) tbltache.getSelectionModel().getSelectedItem();
        if (selectedTache == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Veuillez sélectionner une tâche à modifier.");
            alert.showAndWait();
            return;
        }

        // Récupérer les nouvelles valeurs du formulaire
        String titre = txttitre.getText();
        String description = txtdescription.getText();
        String dateLimiteText = txtdatetache.getText();
        String etat = txtetat.getText();
        Employe selectedEmploye = (Employe) comboxe.getSelectionModel().getSelectedItem();

        // Validation des données
        if (titre.isEmpty() || description.isEmpty() || dateLimiteText.isEmpty() || etat.isEmpty() || selectedEmploye == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Veuillez remplir tous les champs obligatoires.");
            alert.showAndWait();
            return;
        }

        // Convertir la date limite en LocalDate
        LocalDate dateLimite;
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            dateLimite = LocalDate.parse(dateLimiteText, formatter);
        } catch (DateTimeParseException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Format de date invalide. Utilisez le format JJ/MM/AAAA.");
            alert.showAndWait();
            return;
        }

        // Requête SQL pour mettre à jour la tâche
        String sql = "UPDATE tache SET titre = ?, description = ?, date_limite = ?, etat = ?, employe_id = ? WHERE id = ?";
        db.iniPrepare(sql);
        db.getPst().setString(1, titre);
        db.getPst().setString(2, description);
        db.getPst().setDate(3, java.sql.Date.valueOf(dateLimite)); // Conversion en java.sql.Date
        db.getPst().setString(4, etat);
        db.getPst().setLong(5, selectedEmploye.getId());
        db.getPst().setLong(6, selectedTache.getId());

        // Exécuter la mise à jour
        int ok = db.executeMaj();
        if (ok != 0) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Succès");
            alert.setContentText("Tâche modifiée avec succès !");
            alert.showAndWait();
            loadTachesDuManager(); // Recharger la liste des tâches du manager
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("La modification de la tâche a échoué.");
            alert.showAndWait();
        }
    }
    @FXML
    private void SupprimerTache(ActionEvent event) throws SQLException {
        // Récupérer la tâche sélectionnée dans la TableView
        Tache selectedTache = (Tache) tbltache.getSelectionModel().getSelectedItem();
        if (selectedTache == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Veuillez sélectionner une tâche à supprimer.");
            alert.showAndWait();
            return;
        }

        // Confirmer la suppression
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Confirmation");
        confirmAlert.setContentText("Êtes-vous sûr de vouloir supprimer cette tâche ?");
        Optional<ButtonType> result = confirmAlert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            // Requête SQL pour supprimer la tâche
            String sql = "DELETE FROM taches WHERE id = ?";
            db.iniPrepare(sql);
            db.getPst().setLong(1, selectedTache.getId());

            // Exécuter la suppression
            int ok = db.executeMaj();
            if (ok != 0) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Succès");
                alert.setContentText("Tâche supprimée avec succès !");
                alert.showAndWait();
                loadTachesDuManager(); // Recharger la liste des tâches du manager
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setContentText("La suppression de la tâche a échoué.");
                alert.showAndWait();
            }
        }
    }
    public void loadDepartementsDuManager() throws SQLException {
        ObservableList<Departement> departements = FXCollections.observableArrayList();
        int managerId = SessionManager.getInstance().getCurrentUserId(); // Récupérer l'ID du manager connecté

        // Requête SQL pour récupérer les départements gérés par le manager
        String sql = "SELECT id, nom, responsable_id FROM departement WHERE responsable_id = ?";
        db.iniPrepare(sql);
        db.getPst().setInt(1, managerId);
        ResultSet rs = db.executSelect();

        while (rs.next()) {
            Departement dep = new Departement();
            dep.setId(rs.getInt("id"));
            dep.setNom(rs.getString("nom"));
            dep.setResponsable_id(rs.getString("responsable_id"));
            departements.add(dep);
        }

        tbldep.setItems(departements); // Afficher les données dans la TableView
    }
    public void runTime(Label date_time) { // Passer le Label en paramètre pour y afficher l'heure
        new Thread(() -> { // Utilisation d'une lambda pour simplifier le code
            SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss"); // HH pour le format 24 heures
            while (true) {
                try {
                    Thread.sleep(1000); // Pause d'une seconde
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // Mettre à jour l'interface utilisateur sur le thread JavaFX
                Platform.runLater(() -> {
                    String currentTime = formatter.format(new Date()); // Obtenir l'heure actuelle
                    date_time.setText(currentTime); // Mettre à jour le texte du Label
                });
            }
        }).start(); // Démarrer le thread
    }
    public void DisplayMANAGER() {
        String sql = "SELECT * FROM utilisateur WHERE nom_utilisateur = ?";

        try {
            db.iniPrepare(sql);
            db.getPst().setString(1, Data.nom_utilisateur);
            ResultSet rs = db.executSelect();

            if (rs.next()) {
                String nomUtilisateur = rs.getString("nom_utilisateur");
                Long ID = rs.getLong("id");

                // Mettre à jour l'interface utilisateur
                Platform.runLater(() -> {
                    nav_username.setText(nomUtilisateur);
                    id_username.setText(String.valueOf(ID));
                    top_username.setText(nomUtilisateur);
                });
            } else {
                Platform.runLater(() -> {
                    nav_username.setText("Aucun utilisateur trouvé");
                    id_username.setText("");
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
            Platform.runLater(() -> {
                nav_username.setText("Erreur de base de données");
                id_username.setText("");
            });
        }
    }
    @FXML
    private void Deconnexion(ActionEvent event) {
        // Afficher une boîte de dialogue de confirmation
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Confirmation de déconnexion");
        confirmAlert.setHeaderText("Êtes-vous sûr de vouloir vous déconnecter ?");
        confirmAlert.setContentText("Cliquez sur OK pour confirmer ou Annuler pour rester connecté.");

        // Attendre la réponse de l'utilisateur
        Optional<ButtonType> result = confirmAlert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                // 1. Fermer la session
                SessionManager.getInstance().Deconnexion();

                // 2. Charger l'écran de connexion
                Parent root = FXMLLoader.load(getClass().getResource("/com/example/grh/view/LoginView.fxml"));
                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.setTitle("Connexion");
                stage.show();

                // 3. Fermer la fenêtre actuelle
                Stage currentStage = (Stage) btndeconnexion.getScene().getWindow();
                currentStage.close();

            } catch (Exception e) {
                e.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setContentText("Échec de la déconnexion.");
                alert.showAndWait();
            }
        }else {
            System.out.printf("Deconnexion Annuler");
        }
    }
}
