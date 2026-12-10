/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemtokobuku.view;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
/**
 *
 * @author user
 */
public class TokoBukuView {
    private final Stage stage;
    private final TextField idField = new TextField();
    private final TextField judulField = new TextField();
    private final TextField hargaField = new TextField();
    private final TextField qtyField = new TextField();
    private final ComboBox<String> tipeBox = new ComboBox<>();
    private final TextField volumeField = new TextField();
    private final TextField authorField = new TextField();
    private final TextField publisherField = new TextField();
    private final TextField cariIdField = new TextField();

    private final Button tambahBtn = new Button("Tambah Item");
    private final Button cariBtn = new Button("Cari ID (HashMap)");
    private final Button simpanTxtBtn = new Button("Simpan TXT (Stream)");
    private final Button bacaTxtBtn = new Button("Baca TXT");
    private final Button serializeBtn = new Button("Serialize (.ser)");
    private final Button deserializeBtn = new Button("Deserialize (.ser)");
    private final Button pesananDemoBtn = new Button("Simulasi Pesanan");
    private final Button bersihkanBtn = new Button("Reset Form");

    private final TextArea outputArea = new TextArea();
    private final Label statusLabel = new Label("Siap.");

    public TokoBukuView(Stage stage) {
        this.stage = stage;
        initControls();
    }

    private void initControls() {
        tipeBox.getItems().addAll("Buku", "Komik");
        tipeBox.setValue("Buku");

        idField.setPromptText("Contoh: K1213L");
        judulField.setPromptText("Judul buku / komik");
        hargaField.setPromptText("Contoh: 85000");
        qtyField.setPromptText("Contoh: 10");
        volumeField.setPromptText("Vol (khusus Komik)");
        authorField.setPromptText("Author (khusus Komik)");
        publisherField.setPromptText("Publisher (khusus Komik)");
        cariIdField.setPromptText("Cari ID buku...");

        volumeField.setDisable(true);
        authorField.setDisable(true);
        publisherField.setDisable(true);

        outputArea.setEditable(false);
        outputArea.setPrefRowCount(16);
    }

    public Scene buildScene() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(12));

        Label headerLabel = new Label("SISTEM TOKO BUKU — MVC & JAVAFX");
        headerLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(8);
        formGrid.setVgap(8);

        formGrid.add(new Label("Tipe Item:"), 0, 0);
        formGrid.add(tipeBox, 1, 0);
        formGrid.add(new Label("ID:"), 2, 0);
        formGrid.add(idField, 3, 0);

        formGrid.add(new Label("Judul:"), 0, 1);
        formGrid.add(judulField, 1, 1);
        formGrid.add(new Label("Harga (Rp):"), 2, 1);
        formGrid.add(hargaField, 3, 1);

        formGrid.add(new Label("Qty/Stok:"), 0, 2);
        formGrid.add(qtyField, 1, 2);
        formGrid.add(new Label("Volume:"), 2, 2);
        formGrid.add(volumeField, 3, 2);

        formGrid.add(new Label("Author:"), 0, 3);
        formGrid.add(authorField, 1, 3);
        formGrid.add(new Label("Publisher:"), 2, 3);
        formGrid.add(publisherField, 3, 3);

        HBox aksiFormBox = new HBox(8, tambahBtn, bersihkanBtn, pesananDemoBtn);
        HBox cariBox = new HBox(8, new Label("Pencarian:"), cariIdField, cariBtn);
        HBox fileBox = new HBox(8, simpanTxtBtn, bacaTxtBtn, serializeBtn, deserializeBtn);

        VBox topContainer = new VBox(10, headerLabel, formGrid, aksiFormBox, cariBox, fileBox);
        topContainer.setPadding(new Insets(0, 0, 10, 0));

        root.setTop(topContainer);
        root.setCenter(outputArea);
        root.setBottom(statusLabel);
        BorderPane.setMargin(statusLabel, new Insets(8, 0, 0, 0));

        Scene scene = new Scene(root, 820, 560);
        stage.setTitle("Sistem Toko Buku - Shafira (2507071009)");
        stage.setScene(scene);
        return scene;
    }

    public void setKomikFieldsDisabled(boolean disabled) {
        volumeField.setDisable(disabled);
        authorField.setDisable(disabled);
        publisherField.setDisable(disabled);
    }

    public void resetForm() {
        idField.clear();
        judulField.clear();
        hargaField.clear();
        qtyField.clear();
        volumeField.clear();
        authorField.clear();
        publisherField.clear();
    }

    public void tampilkanAlert(Alert.AlertType type, String judul, String pesan) {
        Alert alert = new Alert(type);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public TextField getIdField() { return idField; }
    public TextField getJudulField() { return judulField; }
    public TextField getHargaField() { return hargaField; }
    public TextField getQtyField() { return qtyField; }
    public ComboBox<String> getTipeBox() { return tipeBox; }
    public TextField getVolumeField() { return volumeField; }
    public TextField getAuthorField() { return authorField; }
    public TextField getPublisherField() { return publisherField; }
    public TextField getCariIdField() { return cariIdField; }
    public Button getTambahBtn() { return tambahBtn; }
    public Button getCariBtn() { return cariBtn; }
    public Button getSimpanTxtBtn() { return simpanTxtBtn; }
    public Button getBacaTxtBtn() { return bacaTxtBtn; }
    public Button getSerializeBtn() { return serializeBtn; }
    public Button getDeserializeBtn() { return deserializeBtn; }
    public Button getPesananDemoBtn() { return pesananDemoBtn; }
    public Button getBersihkanBtn() { return bersihkanBtn; }
    public TextArea getOutputArea() { return outputArea; }
    public void setStatus(String text) { statusLabel.setText(text); }
}