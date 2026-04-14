package com.mycompany.labtask3;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;
import javafx.stage.Stage;
import javafx.scene.image.*;



public class App extends Application {

    static void setRoot(String primary) {
        throw new UnsupportedOperationException(); }

    @Override
    public void start(Stage primaryStage){
  
        BorderPane borderPane = new BorderPane();

        //Top Region
        Label titleLabel = new Label("Student Information Form");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titleLabel.setStyle("-fx-text-fill: #2c3e50;");

        BorderPane.setAlignment(titleLabel, Pos.CENTER);
        BorderPane.setMargin(titleLabel, new Insets(20, 10, 20, 10));
        borderPane.setTop(titleLabel);

        //Left region
        // para mag load ang image
        Image logoImage = new Image(getClass().getResourceAsStream("logo.jpeg"));
        ImageView logoView = new ImageView(logoImage);
        
        // for size
        logoView.setFitWidth(100);
        logoView.setFitHeight(100);
        logoView.setPreserveRatio(true);

        VBox leftBox = new VBox(logoView);
        leftBox.setAlignment(Pos.CENTER);
        leftBox.setPadding(new Insets(10, 15, 10, 15));
        borderPane.setLeft(leftBox);

        //Center Region
        Label nameLabel    = new Label("Full Name:");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your full name");

        Label ageLabel    = new Label("Age:");
        TextField ageField = new TextField();
        ageField.setPromptText("Enter your age");

        Label courseLabel    = new Label("Course:");
        TextField courseField = new TextField();
        courseField.setPromptText("Enter your course");

        Button submitButton = new Button("Submit");
        submitButton.setStyle(
            "-fx-background-color: #2980b9;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 8 20 8 20;" +
            "-fx-cursor: hand;"
        );

        //para ma print ang data
        submitButton.setOnAction(e -> {
            System.out.println("===== Form Submitted =====");
            System.out.println("Full Name : " + nameField.getText());
            System.out.println("Age       : " + ageField.getText());
            System.out.println("Course    : " + courseField.getText());
            System.out.println("==========================");
        });

        VBox centerBox = new VBox(10,
            nameLabel, nameField,
            ageLabel, ageField,
            courseLabel, courseField,
            submitButton
        );
        centerBox.setPadding(new Insets(20));
        centerBox.setAlignment(Pos.TOP_LEFT);
        centerBox.setStyle("-fx-background-color: #ffffff;");
        borderPane.setCenter(centerBox);

        //Right Region
        Label instructionLabel = new Label("Please fill out all fields before submitting.");
        instructionLabel.setWrapText(true);
        instructionLabel.setStyle(
            "-fx-font-size: 12px;" +
            "-fx-text-fill: #e74c3c;" +
            "-fx-font-style: italic;"
        );
        instructionLabel.setMaxWidth(140);

        VBox rightBox = new VBox(instructionLabel);
        rightBox.setPadding(new Insets(20, 15, 10, 5));
        rightBox.setAlignment(Pos.TOP_CENTER);
        borderPane.setRight(rightBox);

        //Finally ang bottom
        Label footerLabel = new Label("Thank you for providing your details!");
        footerLabel.setStyle(
            "-fx-font-size: 12px;" +
            "-fx-text-fill: #7f8c8d;"
        );

        Label rightsLabel = new Label("All rights reserve.");
        rightsLabel.setStyle(
            "-fx-font-size: 11px;" +
            "-fx-text-fill: #95a5a6;"
        );

        VBox bottomBox = new VBox(4, footerLabel, rightsLabel);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setPadding(new Insets(15, 10, 15, 10));
        bottomBox.setStyle("-fx-background-color: #ecf0f1; -fx-border-color: #bdc3c7; -fx-border-width: 1 0 0 0;");

        BorderPane.setAlignment(bottomBox, Pos.CENTER);
        borderPane.setBottom(bottomBox);

        borderPane.setStyle("-fx-background-color: #f5f6fa;");

        Scene scene = new Scene(borderPane, 620, 420);
        primaryStage.setTitle("Student Information Form");
        primaryStage.setScene(scene);
        primaryStage.show();
    
    }

    public static void main(String[] args) {
        launch();
    }

}