/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemtokobuku;
import com.mycompany.sistemtokobuku.controller.TokoBukuController;
import com.mycompany.sistemtokobuku.model.RepositoryToko;
import com.mycompany.sistemtokobuku.view.TokoBukuView;
import javafx.application.Application;
import javafx.stage.Stage;
/**
 *
 * @author user
 */
public class SistemTokoBukuApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        RepositoryToko repository = new RepositoryToko();
        TokoBukuView view = new TokoBukuView(primaryStage);
        new TokoBukuController(repository, view);
        view.buildScene();
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}