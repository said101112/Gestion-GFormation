module org.example.gestionformetudiant {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql; // Pour JDBC

    // Les modules additionnels si vous les utilisez
    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;

    // 1. Exporter le package de lancement de l'application (HelloApplication, Models, DAO si besoin public)
    exports org.example.gestionformetudiant;
    // Ouvrir le package de lancement pour le FXMLLoader (pour charger la MainView.fxml si elle est là)
    opens org.example.gestionformetudiant to javafx.fxml;

    // >>>>> LES LIGNES CLÉS MANQUANTES : Accès aux Contrôleurs <<<<<

    // 2. Exporter le package des Contrôleurs pour l'accès public
    exports org.example.gestionformetudiant.Controllers;
    // 3. OUVREZ le package des Contrôleurs pour la Réflexion et l'injection @FXML
    opens org.example.gestionformetudiant.Controllers to javafx.fxml;

}