package com.mycompany.sembako;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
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

    // Komponen informasi dinamis (diperbarui via perbaruiInformasi())
    private Label namaTokoInfo, alamatInfo, pemilikInfo, jumlahJenisBarangInfo, pembeliInfo;

    // Komponen form input & kontrol
    private ComboBox<String> jenisCombo;
    private TextField namaField, stokField, hargaField, expField, pembeliField;
    private TextArea outputArea;

    @Override
    public void start(Stage primaryStage) {
        // 1. Inisialisasi objek domain PBO
        tokoSaya = new Toko("Toko Adipura", "Karang Asem", "Chesuy", "IUMK-2026-001");
        tokoSaya.tambahBarang(new NonKadaluarsa("Beras", 50, 17000));
        tokoSaya.tambahBarang(new BarangKadaluarsa("Tepung Terigu", 50, 14000, "25-12-2026"));
        pembeliAktif = new Pembeli("Budi");

        // 2. Header aplikasi (Top)
        Label titleLabel = new Label("MANAJEMEN TOKO SEMBAKO CHESAK");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        VBox headerBox = new VBox(4, titleLabel);
        headerBox.setPadding(new Insets(12, 20, 4, 20));

        // 3. Grid Informasi Toko & Status Dinamis
        GridPane infoGrid = new GridPane();
        infoGrid.setHgap(12);
        infoGrid.setVgap(8);

        namaTokoInfo = new Label();
        alamatInfo = new Label();
        pemilikInfo = new Label();
        jumlahJenisBarangInfo = new Label();
        pembeliInfo = new Label();

        infoGrid.addRow(0, new Label("Nama Toko:"), namaTokoInfo);
        infoGrid.addRow(1, new Label("Alamat:"), alamatInfo);
        infoGrid.addRow(2, new Label("Pemilik:"), pemilikInfo);
        infoGrid.addRow(3, new Label("Jenis Barang:"), jumlahJenisBarangInfo);
        infoGrid.addRow(4, new Label("Pembeli Aktif:"), pembeliInfo);
        perbaruiInformasi();

        // 4. Form Input Tambah Barang & Pembeli
        jenisCombo = new ComboBox<>();
        jenisCombo.getItems().addAll("NonKadaluarsa", "BarangKadaluarsa");
        jenisCombo.setValue("NonKadaluarsa");
        jenisCombo.setMaxWidth(Double.MAX_VALUE);

        namaField = new TextField();
        namaField.setPromptText("Nama barang (cth: Gula Pasir)");

        stokField = new TextField();
        stokField.setPromptText("Stok / Jumlah beli (angka bulat >= 1)");

        hargaField = new TextField();
        hargaField.setPromptText("Harga satuan (angka bulat >= 0, cth: 16000)");

        expField = new TextField();
        expField.setPromptText("Exp Date (cth: 25-12-2026)");
        expField.setDisable(true);

        pembeliField = new TextField(pembeliAktif.getnamaPembeli());
        pembeliField.setPromptText("Nama pembeli");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(12);
        formGrid.setVgap(8);
        formGrid.addRow(0, new Label("Jenis Barang:"), jenisCombo);
        formGrid.addRow(1, new Label("Nama Barang:"), namaField);
        formGrid.addRow(2, new Label("Stok / Jumlah:"), stokField);
        formGrid.addRow(3, new Label("Harga (Rp):"), hargaField);
        formGrid.addRow(4, new Label("Tgl Kadaluarsa:"), expField);
        formGrid.addRow(5, new Label("Nama Pembeli:"), pembeliField);

        Button btnTambah = new Button("Tambah Barang");
        Button btnReset = new Button("Reset Form");
        Label statusLabel = new Label("Lengkapi form, lalu tekan Tambah Barang atau Reset Form.");
        statusLabel.setWrapText(true);

        HBox formButtons = new HBox(10, btnTambah, btnReset);

        // 5. Tombol Aksi Toko & Area Output
        Button btnDaftar = new Button("Tampilkan Daftar");
        Button btnLayani = new Button("Layani Pembeli");
        Button btnJual = new Button("Jual Barang");
        Button btnBersihkan = new Button("Bersihkan Output");

        HBox actionRow = new HBox(10, btnDaftar, btnLayani, btnJual);

        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefRowCount(8);

        tampilkanRingkasanAwal();

        // 6. Event Handling
        jenisCombo.setOnAction(e -> {
            boolean isExp = "BarangKadaluarsa".equals(jenisCombo.getValue());
            expField.setDisable(!isExp);
            if (!isExp) {
                expField.clear();
            }
        });

        btnTambah.setOnAction(e -> tambahBarangDariForm(statusLabel));
        btnReset.setOnAction(e -> resetForm(statusLabel));
        btnBersihkan.setOnAction(e -> outputArea.clear());
        btnDaftar.setOnAction(e -> tampilkanDaftarBarangGui());
        btnLayani.setOnAction(e -> layaniPembeliDariForm(statusLabel));
        btnJual.setOnAction(e -> jualBarangDariForm(statusLabel));

        // Tekan Enter pada kolom input juga memicu aksi terkait
        hargaField.setOnAction(e -> tambahBarangDariForm(statusLabel));
        expField.setOnAction(e -> tambahBarangDariForm(statusLabel));
        stokField.setOnAction(e -> jualBarangDariForm(statusLabel));
        pembeliField.setOnAction(e -> layaniPembeliDariForm(statusLabel));

        // 7. Layout Utama + ScrollPane
        VBox content = new VBox(
                11,
                new Label("INFORMASI TOKO"),
                infoGrid,
                new Label("FORM INPUT BARANG & TRANSAKSI"),
                formGrid,
                formButtons,
                statusLabel,
                new Label("AKSI TOKO"),
                actionRow,
                new Label("OUTPUT PROGRAM"),
                outputArea,
                btnBersihkan
        );
        content.setPadding(new Insets(20));

        BorderPane root = new BorderPane();
        root.setTop(headerBox);
        root.setCenter(new ScrollPane(content));

        Scene scene = new Scene(root, 850, 740);
        primaryStage.setTitle("Manajemen Toko Sembako Chesak - Modul 14");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void perbaruiInformasi() {
        namaTokoInfo.setText(tokoSaya.namaToko);
        alamatInfo.setText(tokoSaya.alamat);
        pemilikInfo.setText(tokoSaya.pemilik);
        jumlahJenisBarangInfo.setText(tokoSaya.getDaftarBarang().size() + " jenis");
        pembeliInfo.setText(pembeliAktif.getnamaPembeli());
    }

    private void tambahBarangDariForm(Label statusLabel) {
        String jenis = jenisCombo.getValue();
        String nama = namaField.getText().trim();
        String stokText = stokField.getText().trim();
        String hargaText = hargaField.getText().trim();
        String exp = expField.getText().trim();

        if (jenis == null || nama.isEmpty() || stokText.isEmpty() || hargaText.isEmpty()) {
            tampilkanPeringatan("Validasi Form", "Jenis barang, nama barang, stok, dan harga wajib diisi.");
            statusLabel.setText("Gagal: masih ada kolom wajib yang kosong.");
            return;
        }

        if ("BarangKadaluarsa".equals(jenis) && exp.isEmpty()) {
            tampilkanPeringatan("Validasi Form", "Tanggal kadaluarsa wajib diisi untuk BarangKadaluarsa.");
            statusLabel.setText("Gagal: tanggal kadaluarsa belum diisi.");
            return;
        }

        int stok;
        int harga;
        try {
            stok = Integer.parseInt(stokText);
            harga = Integer.parseInt(hargaText);
        } catch (NumberFormatException ex) {
            tampilkanPeringatan("Format Angka Tidak Valid", "Stok dan harga harus berupa bilangan bulat.");
            statusLabel.setText("Gagal: format stok atau harga bukan angka bulat.");
            return;
        }

        if (stok < 0 || harga < 0) {
            tampilkanPeringatan("Nilai Tidak Valid", "Stok dan harga tidak boleh bernilai negatif.");
            statusLabel.setText("Gagal: stok atau harga bernilai negatif.");
            return;
        }

        Barang barangBaru = "BarangKadaluarsa".equals(jenis)
                ? new BarangKadaluarsa(nama, stok, harga, exp)
                : new NonKadaluarsa(nama, stok, harga);

        tokoSaya.tambahBarang(barangBaru);
        perbaruiInformasi();
        statusLabel.setText("Barang '" + nama + "' berhasil ditambahkan.");
        appendOutput("Berhasil menambahkan: " + barangBaru.getnamaBarang()
                + " (Stok: " + barangBaru.getstok()
                + ", Harga: Rp" + barangBaru.getharga() + ")");

        namaField.clear();
        stokField.clear();
        hargaField.clear();
        expField.clear();

        Alert sukses = new Alert(Alert.AlertType.INFORMATION);
        sukses.setTitle("Berhasil");
        sukses.setHeaderText(null);
        sukses.setContentText("Data barang berhasil disimpan ke toko.");
        sukses.showAndWait();
    }

    private void resetForm(Label statusLabel) {
        jenisCombo.setValue("NonKadaluarsa");
        namaField.clear();
        stokField.clear();
        hargaField.clear();
        expField.clear();
        expField.setDisable(true);
        pembeliField.setText(pembeliAktif.getnamaPembeli());
        statusLabel.setText("Form telah direset ke kondisi awal.");
    }

    private void layaniPembeliDariForm(Label statusLabel) {
        String namaPembeli = pembeliField.getText().trim();
        if (namaPembeli.isEmpty()) {
            tampilkanPeringatan("Validasi Pembeli", "Nama pembeli tidak boleh kosong.");
            statusLabel.setText("Gagal: nama pembeli kosong.");
            return;
        }

        pembeliAktif = new Pembeli(namaPembeli);
        perbaruiInformasi();
        statusLabel.setText("Pembeli aktif diatur ke " + pembeliAktif.getnamaPembeli() + ".");
        appendOutput(tokoSaya.namaToko + " melayani " + pembeliAktif.getnamaPembeli());
    }

    private void jualBarangDariForm(Label statusLabel) {
        String namaCari = namaField.getText().trim();
        String jumlahText = stokField.getText().trim();

        if (namaCari.isEmpty() || jumlahText.isEmpty()) {
            tampilkanPeringatan("Validasi Penjualan", "Isi Nama Barang dan Stok / Jumlah untuk melakukan penjualan.");
            statusLabel.setText("Gagal: nama barang atau jumlah beli kosong.");
            return;
        }

        try {
            int jumlah = Integer.parseInt(jumlahText);
            Barang target = cariBarang(namaCari);
            if (target == null) {
                tampilkanPeringatan("Barang Tidak Ditemukan", "Barang '" + namaCari + "' tidak ada di daftar toko.");
                statusLabel.setText("Gagal: barang tidak ditemukan.");
                return;
            }

            String namaPembeli = pembeliField.getText().trim();
            if (!namaPembeli.isEmpty()) {
                pembeliAktif = new Pembeli(namaPembeli);
            }

            tokoSaya.layaniPembeli(pembeliAktif);
            tokoSaya.jualBarang(target, jumlah);
            perbaruiInformasi();

            int subtotal = target.getharga() * jumlah;
            statusLabel.setText("Penjualan " + jumlah + "x " + target.getnamaBarang() + " berhasil.");
            appendOutput("Transaksi berhasil untuk " + pembeliAktif.getnamaPembeli()
                    + ": " + jumlah + "x " + target.getnamaBarang()
                    + " | Total: Rp" + subtotal
                    + " | Sisa stok: " + target.getstok());

            Alert sukses = new Alert(Alert.AlertType.INFORMATION);
            sukses.setTitle("Transaksi Berhasil");
            sukses.setHeaderText(null);
            sukses.setContentText("Berhasil menjual " + jumlah + " " + target.getnamaBarang() + ".");
            sukses.showAndWait();
        } catch (NumberFormatException ex) {
            tampilkanPeringatan("Input Jumlah Tidak Valid", "Jumlah pembelian harus berupa bilangan bulat.");
            statusLabel.setText("Gagal: jumlah beli bukan angka bulat.");
            appendOutput("Input jumlah tidak valid: Masukkan angka bulat pada kolom Stok / Jumlah.");
        } catch (StokTidakValidException ex) {
            tampilkanPeringatan("Stok Tidak Valid", ex.getMessage());
            statusLabel.setText("Gagal: " + ex.getMessage());
            appendOutput("Gagal menjual barang: " + ex.getMessage());
        } finally {
            appendOutput("Proses penjualan selesai.");
        }
    }

    private void tampilkanDaftarBarangGui() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== DAFTAR BARANG DI ").append(tokoSaya.namaToko.toUpperCase()).append(" ===\n");
        for (Barang b : tokoSaya.getDaftarBarang()) {
            String kategori = (b instanceof BarangKadaluarsa bk)
                    ? "Kadaluarsa (" + bk.getTanggalKadaluarsa() + ")"
                    : "Non-Kadaluarsa";
            sb.append("- ").append(b.getnamaBarang())
                    .append(" | Stok: ").append(b.getstok())
                    .append(" | Harga: Rp").append(b.getharga())
                    .append(" | ").append(kategori).append("\n");
        }
        appendOutput(sb.toString().trim());
    }

    private void tampilkanRingkasanAwal() {
        appendOutput("=== SELAMAT DATANG DI MANAJEMEN TOKO SEMBAKO CHESAK ===");
        appendOutput("Toko: " + tokoSaya.namaToko + " | Alamat: " + tokoSaya.alamat + " | Pemilik: " + tokoSaya.pemilik);
        tokoSaya.tampilkanIzin();
    }

    private Barang cariBarang(String nama) {
        for (Barang b : tokoSaya.getDaftarBarang()) {
            if (b.getnamaBarang().equalsIgnoreCase(nama)) {
                return b;
            }
        }
        return null;
    }

    private void tampilkanPeringatan(String judul, String pesan) {
        Alert peringatan = new Alert(Alert.AlertType.WARNING);
        peringatan.setTitle(judul);
        peringatan.setHeaderText("Input tidak valid");
        peringatan.setContentText(pesan);
        peringatan.showAndWait();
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