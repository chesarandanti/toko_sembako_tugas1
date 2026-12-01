package com.mycompany.sembako;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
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

public class Sembako extends Application {

    private Toko tokoSaya;
    private Pembeli pembeliAktif;
    private TextArea outputArea;

    @Override
    public void start(Stage primaryStage) {
        // 1. Inisialisasi objek domain PBO (Toko, IzinUsaha, Barang awal, Pembeli)
        tokoSaya = new Toko("Toko Adipura", "Karang Asem", "Chesuy", "IUMK-2026-001");
        tokoSaya.tambahBarang(new NonKadaluarsa("Beras", 50, 17000));
        tokoSaya.tambahBarang(new BarangKadaluarsa("Tepung Terigu", 50, 14000, "25-12-2026"));
        pembeliAktif = new Pembeli("Budi");

        // 2. Header aplikasi (Top)
        Label titleLabel = new Label("MANAJEMEN TOKO SEMBAKO CHESAK");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        Label infoTokoLabel = new Label(
                "Toko: " + tokoSaya.namaToko
                + " | Alamat: " + tokoSaya.alamat
                + " | Pemilik: " + tokoSaya.pemilik
        );
        VBox headerBox = new VBox(4, titleLabel, infoTokoLabel);
        headerBox.setPadding(new Insets(12));

        // 3. Form tambah barang & transaksi menggunakan GridPane
        GridPane formGrid = new GridPane();
        formGrid.setHgap(10);
        formGrid.setVgap(8);

        ComboBox<String> jenisCombo = new ComboBox<>();
        jenisCombo.getItems().addAll("NonKadaluarsa", "BarangKadaluarsa");
        jenisCombo.setValue("NonKadaluarsa");

        TextField namaField = new TextField();
        namaField.setPromptText("Nama barang (cth: Gula Pasir)");

        TextField stokField = new TextField();
        stokField.setPromptText("Stok / Jumlah (cth: 10)");

        TextField hargaField = new TextField();
        hargaField.setPromptText("Harga (cth: 16000)");

        TextField expField = new TextField();
        expField.setPromptText("Exp Date (cth: 25-12-2026)");
        expField.setDisable(true);

        jenisCombo.setOnAction(e -> {
            boolean isExp = "BarangKadaluarsa".equals(jenisCombo.getValue());
            expField.setDisable(!isExp);
            if (!isExp) {
                expField.clear();
            }
        });

        TextField pembeliField = new TextField(pembeliAktif.getnamaPembeli());
        pembeliField.setPromptText("Nama pembeli");

        formGrid.add(new Label("Jenis Barang:"), 0, 0);
        formGrid.add(jenisCombo, 1, 0);
        formGrid.add(new Label("Nama Barang:"), 0, 1);
        formGrid.add(namaField, 1, 1);
        formGrid.add(new Label("Stok / Jumlah:"), 0, 2);
        formGrid.add(stokField, 1, 2);
        formGrid.add(new Label("Harga (Rp):"), 0, 3);
        formGrid.add(hargaField, 1, 3);
        formGrid.add(new Label("Tgl Kadaluarsa:"), 0, 4);
        formGrid.add(expField, 1, 4);
        formGrid.add(new Label("Nama Pembeli:"), 0, 5);
        formGrid.add(pembeliField, 1, 5);

        // 4. Controls Button & TextArea
        Button btnTambah = new Button("Tambah Barang");
        Button btnDaftar = new Button("Tampilkan Daftar");
        Button btnLayani = new Button("Layani Pembeli");
        Button btnJual = new Button("Jual Barang");

        HBox actionRow1 = new HBox(10, btnTambah, btnDaftar, btnLayani, btnJual);

        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefHeight(220);

        // Tampilkan informasi awal saat aplikasi dibuka
        tampilkanRingkasanAwal();

        // 5. Event Handling untuk tiap Button
        btnTambah.setOnAction(e -> {
            try {
                String nama = namaField.getText().trim();
                int stok = Integer.parseInt(stokField.getText().trim());
                int harga = Integer.parseInt(hargaField.getText().trim());

                if (nama.isEmpty()) {
                    appendOutput("Gagal menambah barang: Nama barang tidak boleh kosong.");
                    return;
                }

                Barang barangBaru;
                if ("BarangKadaluarsa".equals(jenisCombo.getValue())) {
                    String exp = expField.getText().trim();
                    if (exp.isEmpty()) {
                        appendOutput("Gagal menambah barang: Tanggal kadaluarsa wajib diisi.");
                        return;
                    }
                    barangBaru = new BarangKadaluarsa(nama, stok, harga, exp);
                } else {
                    barangBaru = new NonKadaluarsa(nama, stok, harga);
                }

                tokoSaya.tambahBarang(barangBaru);
                appendOutput("Berhasil menambahkan: " + barangBaru.getnamaBarang()
                        + " (Stok: " + barangBaru.getstok() + ", Harga: Rp" + barangBaru.getharga() + ")");
                namaField.clear();
                stokField.clear();
                hargaField.clear();
                expField.clear();
            } catch (NumberFormatException ex) {
                appendOutput("Input tidak valid: Pastikan stok dan harga berupa angka bulat.");
            }
        });

        btnDaftar.setOnAction(e -> {
            StringBuilder sb = new StringBuilder();
            sb.append("=== DAFTAR BARANG DI ").append(tokoSaya.namaToko.toUpperCase()).append(" ===\n");
            for (Barang b : getDaftarBarangToko()) {
                String kategori = (b instanceof BarangKadaluarsa bk)
                        ? "Kadaluarsa (" + bk.getTanggalKadaluarsa() + ")"
                        : "Non-Kadaluarsa";
                sb.append("- ").append(b.getnamaBarang())
                  .append(" | Stok: ").append(b.getstok())
                  .append(" | Harga: Rp").append(b.getharga())
                  .append(" | ").append(kategori).append("\n");
            }
            appendOutput(sb.toString().trim());
        });

        btnLayani.setOnAction(e -> {
            String namaPembeli = pembeliField.getText().trim();
            if (!namaPembeli.isEmpty()) {
                pembeliAktif = new Pembeli(namaPembeli);
            }
            appendOutput(tokoSaya.namaToko + " melayani " + pembeliAktif.getnamaPembeli());
        });

        btnJual.setOnAction(e -> {
            String namaCari = namaField.getText().trim();
            try {
                int jumlah = Integer.parseInt(stokField.getText().trim());
                Barang target = cariBarang(namaCari);
                if (target == null) {
                    appendOutput("Barang '" + namaCari + "' tidak ditemukan di toko.");
                    return;
                }

                String namaPembeli = pembeliField.getText().trim();
                if (!namaPembeli.isEmpty()) {
                    pembeliAktif = new Pembeli(namaPembeli);
                }

                tokoSaya.layaniPembeli(pembeliAktif);
                tokoSaya.jualBarang(target, jumlah);
                int subtotal = target.getharga() * jumlah;
                appendOutput("Transaksi berhasil untuk " + pembeliAktif.getnamaPembeli()
                        + ": " + jumlah + "x " + target.getnamaBarang()
                        + " | Total: Rp" + subtotal
                        + " | Sisa stok: " + target.getstok());
            } catch (NumberFormatException ex) {
                appendOutput("Input jumlah tidak valid: Masukkan angka bulat pada kolom Stok / Jumlah.");
            } catch (StokTidakValidException ex) {
                appendOutput("Gagal menjual barang: " + ex.getMessage());
            } finally {
                appendOutput("Proses penjualan selesai.");
            }
        });

        // 6. Menyusun Layout utama (VBox di dalam BorderPane)
        VBox centerBox = new VBox(12, formGrid, actionRow1, new Label("Log & Hasil Operasi:"), outputArea);
        centerBox.setPadding(new Insets(0, 12, 12, 12));

        BorderPane root = new BorderPane();
        root.setTop(headerBox);
        root.setCenter(centerBox);

        // 7. Membuat Scene dan menampilkan Stage
        Scene scene = new Scene(root, 760, 620);
        primaryStage.setTitle("Manajemen Toko Sembako Chesak");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void tampilkanRingkasanAwal() {
        appendOutput("=== SELAMAT DATANG DI MANAJEMEN TOKO SEMBAKO CHESAK ===");
        appendOutput("Toko: " + tokoSaya.namaToko + " | Alamat: " + tokoSaya.alamat + " | Pemilik: " + tokoSaya.pemilik);
        tokoSaya.tampilkanIzin();
    }

    private Barang cariBarang(String nama) {
        for (Barang b : getDaftarBarangToko()) {
            if (b.getnamaBarang().equalsIgnoreCase(nama)) {
                return b;
            }
        }
        return null;
    }

    private java.util.List<Barang> getDaftarBarangToko() {
        // Memanfaatkan struktur data barang yang sudah dikelola Toko
        java.util.List<Barang> hasil = new java.util.ArrayList<>();
        try {
            var field = Toko.class.getDeclaredField("daftarBarang");
            field.setAccessible(true);
            @SuppressWarnings("unchecked")
            java.util.List<Barang> list = (java.util.List<Barang>) field.get(tokoSaya);
            hasil.addAll(list);
        } catch (ReflectiveOperationException ignored) {
        }
        return hasil;
    }

    private void appendOutput(String pesan) {
        if (outputArea.getText().isEmpty()) {
            outputArea.setText(pesan);
        } else {
            outputArea.appendText("\n" + pesan);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}