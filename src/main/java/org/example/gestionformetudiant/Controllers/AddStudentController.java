package org.example.gestionformetudiant.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.gestionformetudiant.DAO.StudentDAOInterface;
import org.example.gestionformetudiant.Model.Student;

public class AddStudentController {
    @FXML private TextField idField;
    @FXML private TextField nameField;
    @FXML private TextField moyenneField;

    private String formationId;
    private StudentDAOInterface dao;
    private MainController mainCtrl;
    private Stage stage;

    public void init(String fid, StudentDAOInterface dao, MainController mc) {
        this.formationId = fid;
        this.dao = dao;
        this.mainCtrl = mc;
        try { idField.setText(dao.getNextId()); } catch(Exception e) { idField.setText("E???"); }
    }
    public void setStage(Stage s) { this.stage = s; }

    @FXML
    private void handleSave() {
        try {
            float moy = Float.parseFloat(moyenneField.getText());
            Student s = new Student(idField.getText(), nameField.getText(), moy, formationId);
            dao.save(s);
            mainCtrl.loadStudents(formationId);
            stage.close();
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Moyenne invalide").show();
        } catch (IllegalArgumentException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Erreur BDD : " + e.getMessage()).show();
        }
    }
    @FXML private void handleCancel() { stage.close(); }
}