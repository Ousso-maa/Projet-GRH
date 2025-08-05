package com.example.grh.controller;

import com.example.grh.Util.DB;
import com.example.grh.Util.SessionManager;
import com.example.grh.model.*;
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
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class AdminController implements Initializable {
    DB db = new DB();
    @FXML
    private Button btnadd;
    @FXML
    private Button btnmodifemp;
    @FXML
    private Button btnmodifier;
    @FXML
    private Button btnsupemp;
    @FXML
    private Button btnajouttache;
    @FXML
    private Button btnmodiftache;
    @FXML
    private Button btnsuptache;
    @FXML
    private Button btnsupprimer;
    @FXML
    private Button btnmodifdep;
    @FXML
    private Button btnsupdep;
    @FXML
    private Button btnajoutemp;
    @FXML
    private Button btndeconnexion;
    @FXML
    private Label date_time;
    @FXML
    private Label id_username;
    @FXML
    private Label nav_username;
    @FXML
    private Label top_username;
    @FXML
    private TableColumn<Utilisateur,Long> tblid;
    @FXML
    private TableColumn<Utilisateur,String> tblnomuser;

    @FXML
    private TableColumn<Utilisateur,String> tblpassword;

    @FXML
    private TableColumn<Utilisateur,String> tblrole;

    @FXML
    private TableView<Utilisateur> tbluser;
    @FXML
    private TableView<Departement> tbldep;
    @FXML
    private TableColumn<Departement, Long> tbliddep;
    @FXML
    private TableColumn<Departement, String> tblnomdep;
    @FXML
    private TableColumn<Departement, String> tblresp;
    @FXML
    private TableColumn<Employe, String> tbldateembauche;
    @FXML
    private TableColumn<Employe, String> tbldepemp;
    @FXML
    private TableColumn<Employe, Long> tblidemp;
    @FXML
    private TableView<Employe> tblemp;
    @FXML
    private TableColumn<Employe, String> tblnomcomplet;
    @FXML
    private TableColumn<Employe, String> tblposte;
    @FXML
    private TableColumn<Employe, Double> tblsalaire;
    @FXML
    private TableColumn<Tache, Long> idtabltache;
    @FXML
    private TableColumn<Tache, LocalDate> tbldatelimite;
    @FXML
    private TableColumn<Tache, String> tbldescription;
    @FXML
    private TableColumn<Tache, String> tblemptache;
    @FXML
    private TableColumn<Tache, String> tbletat;
    @FXML
    private TableView<Tache> tbltache;
    @FXML
    private TableColumn<Tache, String> tbltitre;
    @FXML
    private TextField txtpwd;
    @FXML
    private TextField txtrole;

    @FXML
    private TextField txtusername;
    @FXML
    private Button btndepartement;

    @FXML
    private Button btnemploye;
    @FXML
    private Button btntache;

    @FXML
    private Button btnuser;
    @FXML
    private AnchorPane form;
    @FXML
    private AnchorPane Paneuser;
    @FXML
    private AnchorPane formdep;
    @FXML
    private AnchorPane formemp;
    @FXML
    private AnchorPane formtache;
    @FXML
    private TextField txtnomdep;
    @FXML
    private ComboBox<Utilisateur> boxmanager;
    @FXML
    private Button btnajoudep;
    @FXML
    private TextField txtdatemp;
    @FXML
    private TextField txtnomemp;
    @FXML
    private TextField txtposteemp;
    @FXML
    private TextField txtsalaireemp;
    @FXML
    private TextField txtdescriptiontache;
    @FXML
    private TextField txtetattache;
    @FXML
    private TextField txttitretache;
    @FXML
    private TextField txtdatelimitetache;
    @FXML
    private ComboBox<Departement> comboxemp;
    @FXML
    private ComboBox<Employe> comboxtache;
    @FXML
    private void Save(ActionEvent event) throws Exception {
        // Récupérer les valeurs des champs
        String username = txtusername.getText();
        String password = txtpwd.getText();  // Mot de passe en clair
        String role = txtrole.getText();

        // Hacher le mot de passe
        String hashedPassword = PasswordHasher.hashPassword(password);

        String sql = "INSERT INTO utilisateur(id,nom_utilisateur,password,role) VALUES(null,?,?,?)";
        db.iniPrepare(sql);
        db.getPst().setString(1, username);
        db.getPst().setString(2, hashedPassword);
        db.getPst().setString(3, role);



        int ok = db.executeMaj();
        if (ok!= 0){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Nouveau enregistrement");
            alert.setContentText("Enregistrement effectuer avec succé");
            alert.showAndWait();
            this.load();
            loadManagers();
        }
    }

    public class PasswordHasher {

        public static String hashPassword(String password) {
            try {
                // Créer une instance de MessageDigest pour SHA-256
                MessageDigest digest = MessageDigest.getInstance("SHA-256");
                // Convertir le mot de passe en tableau de bytes
                byte[] hashBytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));
                // Convertir le tableau de bytes en une chaîne hexadécimale
                StringBuilder hexString = new StringBuilder();
                for (byte b : hashBytes) {
                    String hex = Integer.toHexString(0xff & b);
                    if (hex.length() == 1) hexString.append('0');
                    hexString.append(hex);
                }
                return hexString.toString();
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
                throw new RuntimeException("Erreur lors du hachage du mot de passe", e);
            }
        }
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        tblid.setCellValueFactory(new PropertyValueFactory<>("id"));
        tblnomuser.setCellValueFactory(new PropertyValueFactory<>("nom_utilisateur"));
        tblpassword.setCellValueFactory(new PropertyValueFactory<>("password"));
        tblrole.setCellValueFactory(new PropertyValueFactory<>("role"));

        try {
            load();
            loadManagers();
            runTime(date_time);
            DisplayAdmin();
        }catch (Exception e){
            throw new RuntimeException(e);
        }
        tbluser.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                txtusername.setText(newValue.getNom_utilisateur());
                txtpwd.setText(newValue.getPassword());
                txtrole.setText(newValue.getRole());
            }
        });
        // Lier les colonnes pour les départements
        tbliddep.setCellValueFactory(new PropertyValueFactory<>("id"));
        tblnomdep.setCellValueFactory(new PropertyValueFactory<>("nom"));
        tblresp.setCellValueFactory(new PropertyValueFactory<>("responsable"));

        try {
            loadDepartements(); // Charger les départements
        } catch (SQLException e) {
            e.printStackTrace();
        }
        tbldep.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                txtnomdep.setText(newValue.getNom());
                // Sélectionner le manager dans la ComboBox
                for (Utilisateur manager : boxmanager.getItems()) {
                    if (manager.getNom_utilisateur().equals(newValue.getResponsable_id())) { // Comparaison de noms (String)
                        boxmanager.getSelectionModel().select(manager);
                        break;
                    }
                }
            }
        });
        tblidemp.setCellValueFactory(new PropertyValueFactory<>("id"));
        tblnomcomplet.setCellValueFactory(new PropertyValueFactory<>("nom_complet"));
        tblposte.setCellValueFactory(new PropertyValueFactory<>("poste"));
        tbldateembauche.setCellValueFactory(new PropertyValueFactory<>("date_embauche"));
        tblsalaire.setCellValueFactory(new PropertyValueFactory<>("salaire"));
        tbldepemp.setCellValueFactory(new PropertyValueFactory<>("departement"));

        try {
            loadEmployes();
            loadDepartementsInComboBox();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        tblemp.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                // Remplir les champs avec les informations de l'employé sélectionné
                txtnomemp.setText(newValue.getNom_complet());
                txtposteemp.setText(newValue.getPoste());
                txtdatemp.setText(newValue.getDate_embauche().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                txtsalaireemp.setText(String.valueOf(newValue.getSalaire()));

                // Sélectionner le département dans la ComboBox
                for (Departement dep : comboxemp.getItems()) {
                    if (dep.getId() == newValue.getDepartement_id()) {
                        comboxemp.getSelectionModel().select(dep);
                        break;
                    }
                }
            }
        });
        idtabltache.setCellValueFactory(new PropertyValueFactory<>("id"));
        tbltitre.setCellValueFactory(new PropertyValueFactory<>("titre"));
        tbldescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        tbldatelimite.setCellValueFactory(new PropertyValueFactory<>("date_limite"));
        tbletat.setCellValueFactory(new PropertyValueFactory<>("etat"));
        tblemptache.setCellValueFactory(new PropertyValueFactory<>("employe"));

        try {
            loadTaches();
            loadEmployesInComboBox();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        tbltache.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                // Remplir les champs avec les informations de l'employé sélectionné
                txttitretache.setText(newValue.getTitre());
                txtdescriptiontache.setText(newValue.getDescription());
                txtdatelimitetache.setText(newValue.getDate_limite().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                txtetattache.setText(newValue.getEtat());

                // Sélectionner le département dans la ComboBox
                for (Employe emp : comboxtache.getItems()) {
                    if (emp.getId() == newValue.getEmploye_id()) {
                        comboxtache.getSelectionModel().select(emp);
                        break;
                    }
                }
            }
        });
    }
    public void load() throws Exception{
        List<Utilisateur> listeutilisateur= new ArrayList<>();
        String sql = "SELECT * FROM utilisateur";

        //Recuperation des resultats dans le resultset
        db.iniPrepare(sql);
        ResultSet rs = db.executSelect();

        while (rs.next()){
            Utilisateur u = new Utilisateur();
            u.setId(rs.getInt(1));
            u.setNom_utilisateur(rs.getString(2));
            u.setPassword(rs.getString(3));
            u.setRole(rs.getString(4));
            listeutilisateur.add(u);
        }
        System.out.println("taille"+listeutilisateur.size());
        ObservableList<Utilisateur> listetable = FXCollections.observableArrayList();
        for (Utilisateur u : listeutilisateur)
        {
            listetable.add(u);
        }
        tbluser.setItems(listetable);
    }
    public void Update(ActionEvent event) throws Exception {
        // Récupérer l'utilisateur sélectionné dans la TableView
        Utilisateur u = tbluser.getSelectionModel().getSelectedItem();
        if (u == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Impossible de modifier");
            alert.setHeaderText("Veuillez sélectionner un utilisateur");
            alert.showAndWait();
            return; // Arrêter l'exécution si aucun utilisateur n'est sélectionné
        }

        // Récupérer les nouvelles valeurs des champs
        String newUsername = txtusername.getText();
        String newPassword = txtpwd.getText(); // Mot de passe en clair
        String newRole = txtrole.getText();

        // Hacher le nouveau mot de passe
        String hashedPassword = PasswordHasher.hashPassword(newPassword);

        // Mettre à jour l'objet Utilisateur
        u.setNom_utilisateur(newUsername);
        u.setPassword(hashedPassword); // Utiliser le mot de passe haché
        u.setRole(newRole);

        // Requête SQL pour mettre à jour l'utilisateur dans la base de données
        String sql = "UPDATE utilisateur SET nom_utilisateur=?, password=?, role=? WHERE id=?";
        db.iniPrepare(sql);

        // Définir les paramètres de la requête
        db.getPst().setString(1, u.getNom_utilisateur());
        db.getPst().setString(2, u.getPassword()); // Utiliser le mot de passe haché
        db.getPst().setString(3, u.getRole());
        db.getPst().setLong(4, u.getId());

        // Exécuter la mise à jour
        int ok = db.executeMaj();
        if (ok != 0) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Modification réussie");
            alert.setContentText("La modification a été effectuée avec succès");
            alert.showAndWait();
            loadManagers();

            // Recharger les données pour mettre à jour la TableView
            this.load();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("La modification a échoué");
            alert.showAndWait();
        }
    }

    public void Delete(ActionEvent event) throws Exception {
        Utilisateur u = tbluser.getSelectionModel().getSelectedItem();
        if (u == null){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Aucun utilisateur selectionner");
            alert.setHeaderText("Veuillez selectionner un utilisateur svp!");
            alert.showAndWait();
        }
        String sql = "DELETE FROM utilisateur WHERE id=?";
        db.iniPrepare(sql);
        db.getPst().setLong(1, u.getId());
        int ok = db.executeMaj();
        if (ok!= 0){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Supprimer");
            alert.setHeaderText("supprimer avec succes");
            alert.showAndWait();
            this.load();
            loadManagers();
        }
    }

    public void swithForm(ActionEvent event) throws Exception {
        if (event.getSource() == btnuser){
            Paneuser.setVisible(true);
            Paneuser.toFront(); // Met le formulaire en avant
            formdep.setVisible(false);
            formemp.setVisible(false);
            formtache.setVisible(false);
        }else if (event.getSource() == btndepartement){
            Paneuser.setVisible(false);
            formdep.setVisible(true);
            formdep.toFront();
            formemp.setVisible(false);
            formtache.setVisible(false);
        }else if (event.getSource() == btnemploye){
            Paneuser.setVisible(false);
            formdep.setVisible(false);
            formemp.setVisible(true);
            formemp.toFront(); // Met le formulaire en avant
            formtache.setVisible(false);
        }else if (event.getSource() == btntache){
            Paneuser.setVisible(false);
            formdep.setVisible(false);
            formemp.setVisible(false);
            formtache.setVisible(true);
            formtache.toFront(); // Met le formulaire en avant
        }
    }
    public void AjoutDepartement(ActionEvent event) throws Exception {
        String departementName = txtnomdep.getText();
        Utilisateur selectedManager = boxmanager.getSelectionModel().getSelectedItem();

        if (departementName.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Veuillez saisir un nom de département.");
            alert.showAndWait();
            return;
        }

        String sql = "INSERT INTO departement (nom, responsable_id) VALUES (?, ?)";
        db.iniPrepare(sql);
        db.getPst().setString(1, departementName);

        if (selectedManager != null) {
            db.getPst().setLong(2, selectedManager.getId());
        } else {
            db.getPst().setNull(2, java.sql.Types.INTEGER); // Gérer les NULL
        }

        int ok = db.executeMaj();
        if (ok != 0) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Succès");
            alert.setContentText("Département ajouté avec succès !");
            alert.showAndWait();
            loadDepartements(); // Recharger la liste
            loadManagers();
            loadEmployes();
            loadDepartementsInComboBox();
        }
    }
    public void loadDepartements() throws SQLException {
        ObservableList<Departement> departements = FXCollections.observableArrayList();

        String sql = "SELECT d.id, d.nom, d.responsable_id, u.nom_utilisateur AS responsable " +
                "FROM departement d " +
                "JOIN utilisateur u ON d.responsable_id = u.id " +
                "WHERE u.role = 'MANAGER'";  // Filtre pour les managers uniquement

        db.iniPrepare(sql);
        ResultSet rs = db.executSelect();

        while (rs.next()) {
            Departement d = new Departement();
            d.setId(rs.getInt("id"));
            d.setNom(rs.getString("nom"));
            d.setResponsable(rs.getString("responsable")); // Peut être NULL
            departements.add(d);
        }

        tbldep.setItems(departements);
    }
    private void loadManagers() {
        ObservableList<Utilisateur> managersList = FXCollections.observableArrayList();

        try {
            // Requête corrigée : Utilisation de 'utilisateurs' et vérification du rôle
            String sql = "SELECT id, nom_utilisateur FROM utilisateur WHERE role = 'MANAGER'";
            db.iniPrepare(sql);
            ResultSet rs = db.executSelect();

            while (rs.next()) {
                Utilisateur manager = new Utilisateur();
                manager.setId(rs.getInt("id"));
                manager.setNom_utilisateur(rs.getString("nom_utilisateur"));
                managersList.add(manager);
            }

            boxmanager.setItems(managersList);

            // Afficher le nom d'utilisateur dans la ComboBox
            boxmanager.setConverter(new StringConverter<Utilisateur>() {
                @Override
                public String toString(Utilisateur user) {
                    return user != null ? user.getNom_utilisateur() : "";
                }

                @Override
                public Utilisateur fromString(String string) {
                    return boxmanager.getItems().stream()
                            .filter(user -> user.getNom_utilisateur().equals(string))
                            .findFirst()
                            .orElse(null);
                }
            });

        } catch (SQLException e) {
            e.printStackTrace();
            // Afficher une alerte en cas d'erreur
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur de chargement");
            alert.setContentText("Impossible de charger les managers depuis la base de données.");
            alert.showAndWait();
        }
    }
    @FXML
    private void ModifierDepartement(ActionEvent event) throws SQLException {
        // Récupérer le département sélectionné dans la TableView
        Departement selectedDepartement = tbldep.getSelectionModel().getSelectedItem();
        if (selectedDepartement == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Veuillez sélectionner un département à modifier.");
            alert.showAndWait();
            return;
        }

        // Récupérer les nouvelles valeurs du formulaire
        String newNom = txtnomdep.getText();
        Utilisateur newManager = boxmanager.getSelectionModel().getSelectedItem();

        // Vérifier que le nom n'est pas vide
        if (newNom.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Le nom du département ne peut pas être vide.");
            alert.showAndWait();
            return;
        }

        // Requête SQL pour mettre à jour le département
        String sql = "UPDATE departement SET nom = ?, responsable_id = ? WHERE id = ?";
        db.iniPrepare(sql);
        db.getPst().setString(1, newNom);
        if (newManager != null) {
            db.getPst().setLong(2, newManager.getId());
        } else {
            db.getPst().setNull(2, java.sql.Types.INTEGER); // Gérer les NULL
        }
        db.getPst().setLong(3, selectedDepartement.getId());

        // Exécuter la mise à jour
        int ok = db.executeMaj();
        if (ok != 0) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Succès");
            alert.setContentText("Département modifié avec succès !");
            alert.showAndWait();
            loadDepartements(); // Recharger la liste des départements
            loadEmployes();
            loadDepartementsInComboBox();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("La modification du département a échoué.");
            alert.showAndWait();
        }
    }
    @FXML
    private void SupprimerDepartement(ActionEvent event) throws SQLException {
        // Récupérer le département sélectionné dans la TableView
        Departement selectedDepartement = tbldep.getSelectionModel().getSelectedItem();
        if (selectedDepartement == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Veuillez sélectionner un département à supprimer.");
            alert.showAndWait();
            return;
        }

        // Vérifier si le département contient des employés
        String checkSql = "SELECT COUNT(*) FROM employe WHERE departement_id = ?";
        db.iniPrepare(checkSql);
        db.getPst().setLong(1, selectedDepartement.getId());
        ResultSet rs = db.executSelect();
        if (rs.next() && rs.getInt(1) > 0) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Impossible de supprimer ce département car il contient des employés.");
            alert.showAndWait();
            return;
        }

        // Requête SQL pour supprimer le département
        String sql = "DELETE FROM departement WHERE id = ?";
        db.iniPrepare(sql);
        db.getPst().setLong(1, selectedDepartement.getId());

        // Exécuter la suppression
        int ok = db.executeMaj();
        if (ok != 0) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Succès");
            alert.setContentText("Département supprimé avec succès !");
            alert.showAndWait();
            loadDepartements(); // Recharger la liste des départements
            loadEmployes();
            loadDepartementsInComboBox();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("La suppression du département a échoué.");
            alert.showAndWait();
        }
    }
    @FXML
    private void AjoutEmploye(ActionEvent event) throws SQLException {
        // Récupérer les valeurs du formulaire
        String nomComplet = txtnomemp.getText();
        String poste = txtposteemp.getText();
        String dateEmbaucheText = txtdatemp.getText(); // Date sous forme de String
        String salaireText = txtsalaireemp.getText();
        Departement selectedDepartement = (Departement) comboxemp.getSelectionModel().getSelectedItem();

        // Validation des données
        if (nomComplet.isEmpty() || poste.isEmpty() || dateEmbaucheText.isEmpty() || salaireText.isEmpty() || selectedDepartement == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Veuillez remplir tous les champs obligatoires.");
            alert.showAndWait();
            return;
        }

        // Récupérer la date saisie
        String dateText = txtdatemp.getText();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate dateEmbauche;
        try {
            dateEmbauche = LocalDate.parse(dateText, formatter);
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("La date doit être au format JJ/MM/AAAA (ex: 25/10/2023).");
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

        // Requête SQL pour insérer l'employé
        String sql = "INSERT INTO employes (nom_complet, poste, date_embauche, salaire, departement_id) VALUES (?, ?, ?, ?, ?)";
        db.iniPrepare(sql);
        db.getPst().setString(1, nomComplet);
        db.getPst().setString(2, poste);
        db.getPst().setDate(3, java.sql.Date.valueOf(dateEmbauche)); // Conversion en java.sql.Date
        db.getPst().setDouble(4, salaire);
        db.getPst().setLong(5, selectedDepartement.getId());

        // Exécuter la requête
        int ok = db.executeMaj();
        if (ok != 0) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Succès");
            alert.setContentText("Employé ajouté avec succès !");
            alert.showAndWait();
            loadEmployes(); // Recharger la liste des employés
            loadDepartements();
            loadEmployesInComboBox();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("L'ajout de l'employé a échoué.");
            alert.showAndWait();
            loadTaches();
        }
    }
    public void loadEmployes() throws SQLException {
        ObservableList<Employe> employes = FXCollections.observableArrayList();

        String sql = "SELECT e.id, e.nom_complet, e.poste, e.date_embauche, e.salaire, d.nom AS departement " +
                "FROM employes e " +
                "JOIN departement d ON e.departement_id = d.id";

        db.iniPrepare(sql);
        ResultSet rs = db.executSelect();

        while (rs.next()) {
            Employe emp = new Employe();
            emp.setId(rs.getInt("id"));
            emp.setNom_complet(rs.getString("nom_complet"));
            emp.setPoste(rs.getString("poste"));
            emp.setDate_embauche(rs.getString("date_embauche"));
            emp.setSalaire(rs.getDouble("salaire"));
            emp.setDepartement(rs.getString("departement"));
            employes.add(emp);
        }

        tblemp.setItems(employes);
    }
    public void loadDepartementsInComboBox() throws SQLException {
        ObservableList<Departement> departements = FXCollections.observableArrayList();

        String sql = "SELECT id, nom FROM departement";
        db.iniPrepare(sql);
        ResultSet rs = db.executSelect();

        while (rs.next()) {
            Departement dep = new Departement();
            dep.setId(rs.getInt("id"));
            dep.setNom(rs.getString("nom"));
            departements.add(dep);
        }

        comboxemp.setItems(departements);

        // Afficher le nom du département dans la ComboBox
        comboxemp.setConverter(new StringConverter<Departement>() {
            @Override
            public String toString(Departement departement) {
                return departement != null ? departement.getNom() : "";
            }

            @Override
            public Departement fromString(String string) {
                return comboxemp.getItems().stream()
                        .filter(dep -> dep.getNom().equals(string))
                        .findFirst()
                        .orElse(null);
            }
        });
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
        String nomComplet = txtnomemp.getText();
        String poste = txtposteemp.getText();
        String dateText = txtdatemp.getText();
        String salaireText = txtsalaireemp.getText();
        Departement selectedDepartement = (Departement) comboxemp.getSelectionModel().getSelectedItem();

        // Validation des données
        if (nomComplet.isEmpty() || poste.isEmpty() || dateText.isEmpty() || salaireText.isEmpty() || selectedDepartement == null) {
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
            dateEmbauche = LocalDate.parse(dateText, formatter);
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
        String sql = "UPDATE employes SET nom_complet = ?, poste = ?, date_embauche = ?, salaire = ?, departement_id = ? WHERE id = ?";
        db.iniPrepare(sql);
        db.getPst().setString(1, nomComplet);
        db.getPst().setString(2, poste);
        db.getPst().setDate(3, java.sql.Date.valueOf(dateEmbauche)); // Conversion en java.sql.Date
        db.getPst().setDouble(4, salaire);
        db.getPst().setLong(5, selectedDepartement.getId());
        db.getPst().setLong(6, selectedEmploye.getId());

        // Exécuter la mise à jour
        int ok = db.executeMaj();
        if (ok != 0) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Succès");
            alert.setContentText("Employé modifié avec succès !");
            alert.showAndWait();
            loadEmployes(); // Recharger la liste des employés
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("La modification de l'employé a échoué.");
            alert.showAndWait();
            loadTaches();
            loadEmployes();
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
                loadEmployes(); // Recharger la liste des employés
                loadTaches();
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
        String titre = txttitretache.getText();
        String description = txtdescriptiontache.getText();
        String dateLimiteText = txtdatelimitetache.getText();
        String etat = txtetattache.getText();
        Employe selectedEmploye = (Employe) comboxtache.getSelectionModel().getSelectedItem();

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
            loadTaches(); // Recharger la liste des tâches
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("L'ajout de la tâche a échoué.");
            alert.showAndWait();
            loadEmployesInComboBox();
        }
    }
    public void loadTaches() throws SQLException {
        ObservableList<Tache> taches = FXCollections.observableArrayList();

        String sql = "SELECT t.id, t.titre, t.description, t.date_limite, t.etat, e.nom_complet AS employe " +
                "FROM tache t " +
                "JOIN employes e ON t.employe_id = e.id";

        db.iniPrepare(sql);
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

        tbltache.setItems(taches);
    }
    public void loadEmployesInComboBox() throws SQLException {
        ObservableList<Employe> employes = FXCollections.observableArrayList();

        String sql = "SELECT id, nom_complet FROM employes";
        db.iniPrepare(sql);
        ResultSet rs = db.executSelect();

        while (rs.next()) {
            Employe emp = new Employe();
            emp.setId(rs.getInt("id"));
            emp.setNom_complet(rs.getString("nom_complet"));
            employes.add(emp);
        }

        comboxtache.setItems(employes);

        // Afficher le nom de l'employé dans la ComboBox
        comboxtache.setConverter(new StringConverter<Employe>() {
            @Override
            public String toString(Employe employe) {
                return employe != null ? employe.getNom_complet() : "";
            }

            @Override
            public Employe fromString(String string) {
                return comboxtache.getItems().stream()
                        .filter(emp -> emp.getNom_complet().equals(string))
                        .findFirst()
                        .orElse(null);
            }
        });
    }
    @FXML
    private void ModifierTache(ActionEvent event) throws SQLException {
        // Récupérer l'employé sélectionné dans la TableView
        Tache selectedTache = (Tache) tbltache.getSelectionModel().getSelectedItem();
        if (selectedTache == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Veuillez sélectionner un employé à modifier.");
            alert.showAndWait();
            return;
        }

        // Récupérer les nouvelles valeurs du formulaire
        String Titre = txttitretache.getText();
        String Description = txtdescriptiontache.getText();
        String dateText = txtdatelimitetache.getText();
        String Etat = txtetattache.getText();
        Employe selectedEmploye = (Employe) comboxtache.getSelectionModel().getSelectedItem();

        // Validation des données
        if (Titre.isEmpty() || Description.isEmpty() || dateText.isEmpty() || Etat.isEmpty() || selectedEmploye == null) {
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
            dateEmbauche = LocalDate.parse(dateText, formatter);
        } catch (DateTimeParseException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Format de date invalide. Utilisez le format JJ/MM/AAAA.");
            alert.showAndWait();
            return;
        }



        // Requête SQL pour mettre à jour l'employé
        String sql = "UPDATE tache SET titre = ?, description = ?, date_limite = ?, etat = ?, employe_id = ? WHERE id = ?";
        db.iniPrepare(sql);
        db.getPst().setString(1, Titre);
        db.getPst().setString(2, Description);
        db.getPst().setDate(3, java.sql.Date.valueOf(dateEmbauche)); // Conversion en java.sql.Date
        db.getPst().setString(4, Etat);
        db.getPst().setLong(5, selectedEmploye.getId());
        db.getPst().setLong(6, selectedTache.getId());

        // Exécuter la mise à jour
        int ok = db.executeMaj();
        if (ok != 0) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Succès");
            alert.setContentText("Tache modifié avec succès !");
            alert.showAndWait();
            loadTaches(); // Recharge toute la liste des tâches
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("La modification du tache a échoué.");
            alert.showAndWait();
        }
    }
    @FXML
    private void SupprimerTache(ActionEvent event) throws SQLException {
        // Récupérer l'employé sélectionné dans la TableView
        Tache selectedTache = (Tache) tbltache.getSelectionModel().getSelectedItem();
        if (selectedTache == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Veuillez sélectionner une tache à supprimer.");
            alert.showAndWait();
            return;
        }

        // Confirmer la suppression
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Confirmation");
        confirmAlert.setContentText("Êtes-vous sûr de vouloir supprimer cet tache?");
        Optional<ButtonType> result = confirmAlert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            // Requête SQL pour supprimer l'employé
            String sql = "DELETE FROM tache WHERE id = ?";
            db.iniPrepare(sql);
            db.getPst().setLong(1, selectedTache.getId());

            // Exécuter la suppression
            int ok = db.executeMaj();
            if (ok != 0) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Succès");
                alert.setContentText("Tache supprimé avec succès !");
                alert.showAndWait();
                loadTaches(); // Recharger la liste des employés
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setContentText("La suppression de la tache a échoué.");
                alert.showAndWait();
            }
        }
    }
    public void runTime(Label date_time) { // Passer le Label en paramètre pour y afficher l'heure
        new Thread(() -> { // Utilisation d'une lambda pour simplifier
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
    public void DisplayAdmin() {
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
                    id_username.setId(String.valueOf(ID));
                    top_username.setText(nomUtilisateur);
                });
            } else {
                Platform.runLater(() -> {
                    nav_username.setText("Aucun utilisateur trouvé");
                    id_username.setId("");
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
            Platform.runLater(() -> {
               nav_username.setText("Erreur de base de données");
                id_username.setId("");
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
            System.out.print("Deconnexion Annuler");
        }
    }
}
