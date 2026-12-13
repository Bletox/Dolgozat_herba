/*
* File: MainController.java
* Author: Lengyel István
* Copyright: 2026, Lengyel István
* Group: Szoft II/N
* Date: 2026-12-13
* Github: https://github.com/Bletox/Dolgozat_herba.git
* Licenc: MIT
*/

package com.example;

import java.util.List;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {

    @FXML
    private TableView<Plant> plantTable;

    @FXML
    private TableColumn<Plant, Integer> idColumn;

    @FXML
    private TableColumn<Plant, String> nameColumn;

    private final PlantFetcher fetcher = new RestPlantFetcher();

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        loadPlants();
    }

    private void loadPlants() {
        Task<List<Plant>> task = new Task<>() {
            @Override
            protected List<Plant> call() throws Exception {
                return fetcher.getPlants();
            }
        };

        task.setOnSucceeded(e ->
                plantTable.setItems(FXCollections.observableArrayList(task.getValue())));

        task.setOnFailed(e -> {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Hiba");
            alert.setHeaderText("Nem sikerült lekérdezni az adatokat.");
            alert.setContentText("Fut a szerver?\n\n" + task.getException().getMessage());
            alert.showAndWait();
        });

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();
    }

    @FXML
    private void onAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Névjegy");
        alert.setHeaderText("Herba növénylekérdező");
        alert.setContentText("Készítette: Lengyel István\nCsoport: Szoft II/N\n2026");
        alert.showAndWait();
    }

    @FXML
    private void onExit() {
        Platform.exit();
    }
}