package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import utils.NavigationService;

public class SidebarController {

    @FXML
    private Button btnProduits;

    @FXML
    private Button btnCategories;

    @FXML
    private Button btnDashboard;

    @FXML
    public void initialize() {
        // Navigation vers l'onglet Produits
        btnProduits.setOnAction(e -> NavigationService.getInstance().navigateByName("Produits"));

        // Navigation vers l'onglet Catégories
        btnCategories.setOnAction(e -> NavigationService.getInstance().navigateByName("Catégories"));

        // Navigation vers l'onglet Dashboard
        btnDashboard.setOnAction(e -> NavigationService.getInstance().navigateByName("Dashboard"));
    }
}

