package com.mycompany.sembako.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class SembakoView {

    private final BorderPane root;

    // Label informasi dinamis
    private final Label namaTokoInfo = new Label();
    private final Label alamatInfo = new Label();
    private final Label pemilikInfo = new Label();
    private final Label jumlahJenisBarangInfo = new Label();
    private final Label pembeliInfo = new Label();

    // Komponen form input
    private final ComboBox<String> jenisCombo = new ComboBox<>();
    private final TextField namaField = new TextField();
    private final TextField stokField = new TextField();
    private final TextField hargaField = new TextField();
    private final TextField expField = new TextField();
    private final TextField pembeliField = new TextField();

    // Status, output, dan tombol
    private final Label statusLabel = new Label("Lengkapi form, lalu tekan Tambah Barang atau Reset Form.");
    private final TextArea outputArea = new TextArea();

    private final Button btnTambah = new Button("Tambah Barang");
    private final Button btnReset = new Button("Reset Form");
    private final Button btnDaftar = new Button("Tampilkan Daftar");
    private final Button btnLayani = new Button("Layani Pembeli");
    private final Button btnJual = new Button("Jual Barang");
    private final Button btnBersihkan = new Button("Bersihkan Output");

    public SembakoView() {
        root = new BorderPane();
        root.setStyle("-fx-background-color: #F3F6FA;");

        // HEADER (Deep Navy + aksen Teal)
        Label brand = new Label("PORTAL TOKO SEMBAKO");
        brand.setStyle("-fx-text-fill: #99F6E4; -fx-font-size: 11px; -fx-font-weight: bold;");

        Label title = new Label("Manajemen Toko Sembako Chesak");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 22px; -fx-font-weight: bold;");

        Label subtitle = new Label("Pengelolaan Stok Barang, Transaksi Pembeli, dan Validasi Data (MVC)");
        subtitle.setStyle("-fx-text-fill: #CBD5E1; -fx-font-size: 12px;");

        VBox header = new VBox(6, brand, title, subtitle);
        header.setPadding(new Insets(22));
        header.setStyle("-fx-background-color: #153B50; -fx-background-radius: 14;");

        // KARTU INFORMASI TOKO
        VBox infoCard = buatKartu("INFORMASI TOKO");
        GridPane infoGrid = new GridPane();
        infoGrid.setHgap(18);
        infoGrid.setVgap(10);
        tambahBarisInfo(infoGrid, 0, "Nama Toko", namaTokoInfo);
        tambahBarisInfo(infoGrid, 1, "Alamat", alamatInfo);
        tambahBarisInfo(infoGrid, 2, "Pemilik", pemilikInfo);
        tambahBarisInfo(infoGrid, 3, "Jenis Barang", jumlahJenisBarangInfo);
        tambahBarisInfo(infoGrid, 4, "Pembeli Aktif", pembeliInfo);
        infoCard.getChildren().add(infoGrid);

        // KARTU FORM INPUT BARANG & TRANSAKSI
        VBox formCard = buatKartu("FORM INPUT BARANG & TRANSAKSI");
        jenisCombo.getItems().addAll("NonKadaluarsa", "BarangKadaluarsa");
        jenisCombo.setValue("NonKadaluarsa");
        jenisCombo.setMaxWidth(Double.MAX_VALUE);

        namaField.setPromptText("Nama barang (cth: Gula Pasir)");
        stokField.setPromptText("Stok / Jumlah beli (angka bulat >= 1)");
        hargaField.setPromptText("Harga satuan (angka bulat >= 0, cth: 16000)");
        expField.setPromptText("Exp Date (cth: 25-12-2026)");
        expField.setDisable(true);
        pembeliField.setPromptText("Nama pembeli");

        namaField.setMaxWidth(Double.MAX_VALUE);
        stokField.setMaxWidth(Double.MAX_VALUE);
        hargaField.setMaxWidth(Double.MAX_VALUE);
        expField.setMaxWidth(Double.MAX_VALUE);
        pembeliField.setMaxWidth(Double.MAX_VALUE);

        aturGayaInput(jenisCombo);
        aturGayaInput(namaField);
        aturGayaInput(stokField);
        aturGayaInput(hargaField);
        aturGayaInput(expField);
        aturGayaInput(pembeliField);

        GridPane formGrid = new GridPane();
        formGrid.setHgap(15);
        formGrid.setVgap(10);
        ColumnConstraints labelCol = new ColumnConstraints(130);
        ColumnConstraints inputCol = new ColumnConstraints();
        inputCol.setHgrow(Priority.ALWAYS);
        formGrid.getColumnConstraints().addAll(labelCol, inputCol);

        formGrid.addRow(0, new Label("Jenis Barang:"), jenisCombo);
        formGrid.addRow(1, new Label("Nama Barang:"), namaField);
        formGrid.addRow(2, new Label("Stok / Jumlah:"), stokField);
        formGrid.addRow(3, new Label("Harga (Rp):"), hargaField);
        formGrid.addRow(4, new Label("Tgl Kadaluarsa:"), expField);
        formGrid.addRow(5, new Label("Nama Pembeli:"), pembeliField);

        btnTambah.setStyle(
                "-fx-background-color: #0D9488; -fx-text-fill: white; "
                + "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 9 18;"
        );
        btnReset.setStyle(
                "-fx-background-color: #E2E8F0; -fx-text-fill: #334155; "
                + "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 9 18;"
        );

        statusLabel.setWrapText(true);
        statusLabel.setStyle(
                "-fx-text-fill: #0F766E; -fx-background-color: #EAF7F5; "
                + "-fx-background-radius: 8; -fx-padding: 9;"
        );

        HBox formButtons = new HBox(10, btnTambah, btnReset);
        formButtons.setAlignment(Pos.CENTER_LEFT);
        formCard.getChildren().addAll(formGrid, formButtons, statusLabel);

        // KARTU AKSI TOKO
        VBox aksiCard = buatKartu("AKSI TOKO");
        FlowPane actionButtons = new FlowPane(8, 8);
        actionButtons.getChildren().addAll(btnDaftar, btnLayani, btnJual);
        aturGayaTombol(btnDaftar);
        aturGayaTombol(btnLayani);
        aturGayaTombol(btnJual);
        aksiCard.getChildren().add(actionButtons);

        // KARTU OUTPUT PROGRAM
        VBox outputCard = buatKartu("OUTPUT PROGRAM");
        outputArea.setEditable(false);
        outputArea.setWrapText(true);
        outputArea.setPrefRowCount(8);
        outputArea.setStyle(
                "-fx-control-inner-background: #F8FAFC; -fx-border-color: #E2E8F0; "
                + "-fx-border-radius: 8; -fx-background-radius: 8;"
        );
        aturGayaTombol(btnBersihkan);
        outputCard.getChildren().addAll(outputArea, btnBersihkan);

        // SUSUNAN KONTEN & SCROLLPANE
        VBox content = new VBox(16, header, infoCard, formCard, aksiCard, outputCard);
        content.setPadding(new Insets(22));
        content.setMaxWidth(1000);

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background: #F3F6FA; -fx-background-color: #F3F6FA;");

        root.setCenter(scrollPane);
    }

    private VBox buatKartu(String judul) {
        VBox card = new VBox(12);
        card.setPadding(new Insets(18));
        card.setStyle(
                "-fx-background-color: white; -fx-background-radius: 14; "
                + "-fx-border-color: #E2E8F0; -fx-border-radius: 14; "
                + "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.06), 10, 0, 0, 3);"
        );
        Label heading = new Label(judul);
        heading.setStyle("-fx-text-fill: #153B50; -fx-font-size: 14px; -fx-font-weight: bold;");
        card.getChildren().add(heading);
        return card;
    }

    private void tambahBarisInfo(GridPane grid, int baris, String teks, Label nilai) {
        Label label = new Label(teks);
        label.setStyle("-fx-text-fill: #64748B; -fx-font-weight: bold;");
        nilai.setStyle("-fx-text-fill: #153B50; -fx-font-weight: bold;");
        grid.addRow(baris, label, nilai);
    }

    private void aturGayaInput(Control input) {
        input.setStyle(
                "-fx-background-color: #F8FAFC; -fx-border-color: #CBD5E1; "
                + "-fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 8;"
        );
    }

    private void aturGayaTombol(Button tombol) {
        tombol.setStyle(
                "-fx-background-color: #EAF2F8; -fx-text-fill: #153B50; "
                + "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 9 14;"
        );
    }

    public Parent getRoot() {
        return root;
    }

    public String getJenisInput() {
        return jenisCombo.getValue();
    }

    public String getNamaInput() {
        return namaField.getText();
    }

    public String getStokInput() {
        return stokField.getText();
    }

    public String getHargaInput() {
        return hargaField.getText();
    }

    public String getExpInput() {
        return expField.getText();
    }

    public String getPembeliInput() {
        return pembeliField.getText();
    }

    public void tampilkanInformasiToko(String namaToko, String alamat, String pemilik, int jumlahJenis, String pembeliAktif) {
        namaTokoInfo.setText(namaToko);
        alamatInfo.setText(alamat);
        pemilikInfo.setText(pemilik);
        jumlahJenisBarangInfo.setText(jumlahJenis + " jenis");
        pembeliInfo.setText(pembeliAktif);
    }

    public void isiForm(String namaPembeli) {
        jenisCombo.setValue("NonKadaluarsa");
        namaField.clear();
        stokField.clear();
        hargaField.clear();
        expField.clear();
        expField.setDisable(true);
        pembeliField.setText(namaPembeli);
    }

    public void aturFieldKadaluarsa() {
        boolean isExp = "BarangKadaluarsa".equals(jenisCombo.getValue());
        expField.setDisable(!isExp);
        if (!isExp) {
            expField.clear();
        }
    }

    public void clearFormBarang() {
        namaField.clear();
        stokField.clear();
        hargaField.clear();
        expField.clear();
    }

    public void setStatus(String pesan) {
        statusLabel.setText(pesan);
    }

    public void appendOutput(String teks) {
        if (outputArea.getText().isEmpty()) {
            outputArea.setText(teks);
        } else {
            outputArea.appendText("\n" + teks);
        }
    }

    public void clearOutput() {
        outputArea.clear();
    }

    public void tampilkanAlert(Alert.AlertType type, String judul, String pesan) {
        Alert alert = new Alert(type);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public ComboBox<String> getJenisCombo() {
        return jenisCombo;
    }

    public TextField getStokField() {
        return stokField;
    }

    public TextField getHargaField() {
        return hargaField;
    }

    public TextField getExpField() {
        return expField;
    }

    public TextField getPembeliField() {
        return pembeliField;
    }

    public Button getBtnTambah() {
        return btnTambah;
    }

    public Button getBtnReset() {
        return btnReset;
    }

    public Button getBtnDaftar() {
        return btnDaftar;
    }

    public Button getBtnLayani() {
        return btnLayani;
    }

    public Button getBtnJual() {
        return btnJual;
    }

    public Button getBtnBersihkan() {
        return btnBersihkan;
    }
}