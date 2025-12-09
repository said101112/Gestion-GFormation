package org.example.gestionformetudiant.Controllers;

import javafx.beans.property.SimpleFloatProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.gestionformetudiant.DAO.*;
import org.example.gestionformetudiant.Model.*;

import java.io.IOException;
import java.sql.SQLException;

public class MainController {

    // --- Menu ---
    @FXML private Button btnMenuFormations;
    @FXML private Button btnMenuEtudiants;
    @FXML private VBox viewFormations;
    @FXML private VBox viewStudents;

    // --- Formations ---
    @FXML private TextField txtNewFormation;
    @FXML private TableView<Formation> tableFormations;
    @FXML private TableColumn<Formation, String> colFId;
    @FXML private TableColumn<Formation, String> colFName;

    // --- Étudiants ---
    @FXML private ComboBox<Formation> comboFormations;
    @FXML private Label lblMoyenne;
    @FXML private TableView<Student> tableStudents;
    @FXML private TableColumn<Student, String> colSId;
    @FXML private TableColumn<Student, String> colSName;
    @FXML private TableColumn<Student, Float> colSMoyenne;
    @FXML private TableColumn<Student, String> colSFormation;

    private final FormationDAOInterface formationDAO = new FormationDAO();
    private final StudentDAOInterface studentDAO = new StudentDAO();

    @FXML
    public void initialize() {
        // Setup Colonnes
        colFId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getId()));
        colFName.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getName()));

        colSId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getId()));
        colSName.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getName()));
        colSMoyenne.setCellValueFactory(d -> new SimpleFloatProperty(d.getValue().getMoyenne()).asObject());
        colSFormation.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getFormationId()));

        // Charger Données initiales
        loadFormations();
        showFormations(null); // Vue par défaut

        // Listener filtre
        comboFormations.getSelectionModel().selectedItemProperty().addListener((obs, oldV, newV) -> {
            if(newV != null) loadStudents(newV.getId());
        });
    }

    // --- Navigation ---
    @FXML
    public void showFormations(javafx.event.ActionEvent e) { showFormations(); }
    private void showFormations() {
        viewFormations.setVisible(true);
        viewStudents.setVisible(false);
        styleMenu(btnMenuFormations);
    }

    @FXML
    public void showStudents(javafx.event.ActionEvent e) {
        viewFormations.setVisible(false);
        viewStudents.setVisible(true);
        styleMenu(btnMenuEtudiants);
        loadFormations(); // Refresh combo
    }

    private void styleMenu(Button active) {
        btnMenuFormations.getStyleClass().remove("menu-btn-active");
        btnMenuEtudiants.getStyleClass().remove("menu-btn-active");
        active.getStyleClass().add("menu-btn-active");
    }

    // --- Actions ---
    @FXML
    private void handleCreateFormation() {
        String name = txtNewFormation.getText().trim();
        if(name.isEmpty()) return;
        try {
            String id = formationDAO.getNextId();
            formationDAO.save(new Formation(id, name));
            txtNewFormation.clear();
            loadFormations();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @FXML
    private void handleOpenAddStudent() {
        Formation form = comboFormations.getSelectionModel().getSelectedItem();
        if(form == null) {
            new Alert(Alert.AlertType.WARNING, "Veuillez sélectionner une formation.").show();
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/gestionformetudiant/AddStudentDialog.fxml"));
            Stage stage = new Stage();
            stage.initModality(Modality.WINDOW_MODAL);
            stage.setScene(new Scene(loader.load()));

            AddStudentController ctrl = loader.getController();
            ctrl.init(form.getId(), studentDAO, this);
            ctrl.setStage(stage);

            stage.showAndWait();
        } catch (IOException e) { e.printStackTrace(); }
    }

    // --- Data Loaders ---
    public void loadFormations() {
        try {
            var list = FXCollections.observableArrayList(formationDAO.getAll());
            tableFormations.setItems(list);
            comboFormations.setItems(list);
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void loadStudents(String formationId) {
        try {
            tableStudents.setItems(FXCollections.observableArrayList(studentDAO.getStudentsByFormationId(formationId)));
            float avg = studentDAO.getFormationAverage(formationId);
            lblMoyenne.setText(String.format("Moyenne : %.2f / 20", avg));
        } catch (SQLException e) { e.printStackTrace(); }
    }
}