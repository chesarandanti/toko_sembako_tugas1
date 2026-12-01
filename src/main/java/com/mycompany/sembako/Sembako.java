package com.mycompany.sembako;

import com.mycompany.sembako.controller.SembakoController;
import com.mycompany.sembako.model.BarangKadaluarsa;
import com.mycompany.sembako.model.NonKadaluarsa;
import com.mycompany.sembako.model.Pembeli;
import com.mycompany.sembako.model.Toko;
import com.mycompany.sembako.view.SembakoView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Sembako extends Application {

    private SembakoController controller;

    @Override
    public void start(Stage primaryStage) {
        // 1. Inisialisasi Model
        Toko tokoSaya = new Toko("Toko Adipura", "Karang Asem", "Chesuy", "IUMK-2026-001");
        tokoSaya.tambahBarang(new NonKadaluarsa("Beras", 50, 17000));
        tokoSaya.tambahBarang(new BarangKadaluarsa("Tepung Terigu", 50, 14000, "25-12-2026"));
        Pembeli pembeliAwal = new Pembeli("Budi");

        // 2. Inisialisasi View & Controller
        SembakoView view = new SembakoView();
        controller = new SembakoController(tokoSaya, pembeliAwal, view);

        // 3. Tampilkan Stage
        Scene scene = new Scene(view.getRoot(), 1000, 820);
        primaryStage.setTitle("Manajemen Toko Sembako Chesak - MVC");
        primaryStage.setMinWidth(850);
        primaryStage.setMinHeight(700);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}