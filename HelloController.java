package com.example.leltargui;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HelloController {
    @FXML
    public ListView leltarView;
    @FXML
    public ComboBox evCb;
    @FXML
    public ListView adatView;
    @FXML
    public Label adatLabel;

    List<Integer> evList = new ArrayList<>();

    ObservableList<Leltar> leltar = FXCollections.observableArrayList();

    private FileChooser fc = new FileChooser();

    public void initialize(){
        evCb.setDisable(true);
        fc.setInitialDirectory(new File("./"));
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV fájlok","*.csv"));
    }

    public void onMegnyitasClick(ActionEvent actionEvent) {
        File fbe = fc.showOpenDialog(leltarView.getScene().getWindow());
        leltarView.getItems().clear();
        readData(fbe);
        System.out.println("beolvasott adatok: " + leltar.size());
        evList = leltar.stream().map(obj->obj.getBeszerzEv()).distinct().sorted().toList();
        leltar.forEach((obj)->leltarView.getItems().add(obj));
        evList.forEach((obj)->evCb.getItems().add(String.format("%d adatai",obj)));
        evCb.setDisable(false);
        evCb.getSelectionModel().select(0);
        szures();
    }

    public void szures() {
        int evIndex = evCb.getSelectionModel().getSelectedIndex();
        int keresettEv = evList.get(evIndex);
        adatView.getItems().clear();
        List<Leltar> keres = leltar.stream().filter(obj->obj.getBeszerzEv()==keresettEv).toList();
        keres.forEach((obj)->adatView.getItems().add(String.format("%d x %s = %,d,-Ft",obj.getDarab(),obj.getMenevezes(),obj.getDarab()*obj.getEgysegar())));
        int osszAr = 0;
        for(Leltar elem:keres){
            osszAr+=elem.getDarab()*elem.getEgysegar();
        }
        adatLabel.setText(String.format("%s darab / %,d,-Ft",keres.size(),osszAr));
    }

    public void readData(File fbe){
        leltar.clear();
        try(Scanner scanner = new Scanner(fbe)){
            scanner.nextLine();
            while (scanner.hasNextLine()){
                leltar.add(new Leltar(scanner.nextLine()));
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public void onKilepesClick(ActionEvent actionEvent) {
        Platform.exit();
    }

    public void onNevjegyClick(ActionEvent actionEvent) {
        Alert info = new Alert(Alert.AlertType.INFORMATION);
        info.setTitle("Névjegy");
        info.setHeaderText(null);
        info.setContentText("Leltár v1.0.0\n (C) Kandó");
        info.showAndWait();
    }
}
