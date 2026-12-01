package com.mycompany.sembako.controller;

import com.mycompany.sembako.model.Barang;
import com.mycompany.sembako.model.BarangKadaluarsa;
import com.mycompany.sembako.model.NonKadaluarsa;
import com.mycompany.sembako.model.Pembeli;
import com.mycompany.sembako.model.StokTidakValidException;
import com.mycompany.sembako.model.Toko;
import com.mycompany.sembako.view.SembakoView;
import javafx.scene.control.Alert;

public class SembakoController {

    private final Toko toko;
    private Pembeli pembeliAktif;
    private final SembakoView view;

    public SembakoController(Toko toko, Pembeli pembeliAwal, SembakoView view) {
        this.toko = toko;
        this.pembeliAktif = pembeliAwal;
        this.view = view;

        aturEvent();
        perbaruiInformasi();
        view.isiForm(pembeliAktif.getnamaPembeli());
        tampilkanRingkasanAwal();
    }

    private void aturEvent() {
        view.getJenisCombo().setOnAction(e -> view.aturFieldKadaluarsa());
        view.getBtnTambah().setOnAction(e -> tambahBarangDariForm());
        view.getBtnReset().setOnAction(e -> resetForm());
        view.getBtnBersihkan().setOnAction(e -> view.clearOutput());
        view.getBtnDaftar().setOnAction(e -> tampilkanDaftarBarang());
        view.getBtnLayani().setOnAction(e -> layaniPembeli());
        view.getBtnJual().setOnAction(e -> jualBarang());

        view.getHargaField().setOnAction(e -> tambahBarangDariForm());
        view.getExpField().setOnAction(e -> tambahBarangDariForm());
        view.getStokField().setOnAction(e -> jualBarang());
        view.getPembeliField().setOnAction(e -> layaniPembeli());
    }

    private void perbaruiInformasi() {
        view.tampilkanInformasiToko(
                toko.namaToko,
                toko.alamat,
                toko.pemilik,
                toko.getDaftarBarang().size(),
                pembeliAktif.getnamaPembeli()
        );
    }

    private void tambahBarangDariForm() {
        String jenis = view.getJenisInput();
        String nama = view.getNamaInput().trim();
        String stokText = view.getStokInput().trim();
        String hargaText = view.getHargaInput().trim();
        String exp = view.getExpInput().trim();

        if (jenis == null || nama.isEmpty() || stokText.isEmpty() || hargaText.isEmpty()) {
            view.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Validasi Form",
                    "Jenis barang, nama barang, stok, dan harga wajib diisi."
            );
            view.setStatus("Gagal: masih ada kolom wajib yang kosong.");
            return;
        }

        if ("BarangKadaluarsa".equals(jenis) && exp.isEmpty()) {
            view.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Validasi Form",
                    "Tanggal kadaluarsa wajib diisi untuk BarangKadaluarsa."
            );
            view.setStatus("Gagal: tanggal kadaluarsa belum diisi.");
            return;
        }

        int stok;
        int harga;
        try {
            stok = Integer.parseInt(stokText);
            harga = Integer.parseInt(hargaText);
        } catch (NumberFormatException ex) {
            view.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Format Angka Tidak Valid",
                    "Stok dan harga harus berupa bilangan bulat."
            );
            view.setStatus("Gagal: format stok atau harga bukan angka bulat.");
            return;
        }

        if (stok < 0 || harga < 0) {
            view.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Nilai Tidak Valid",
                    "Stok dan harga tidak boleh bernilai negatif."
            );
            view.setStatus("Gagal: stok atau harga bernilai negatif.");
            return;
        }

        Barang barangBaru = "BarangKadaluarsa".equals(jenis)
                ? new BarangKadaluarsa(nama, stok, harga, exp)
                : new NonKadaluarsa(nama, stok, harga);

        toko.tambahBarang(barangBaru);
        perbaruiInformasi();
        view.clearFormBarang();
        view.setStatus("Barang '" + nama + "' berhasil ditambahkan.");
        view.appendOutput(
                "Berhasil menambahkan: " + barangBaru.getnamaBarang()
                + " (Stok: " + barangBaru.getstok()
                + ", Harga: Rp" + barangBaru.getharga() + ")"
        );

        view.tampilkanAlert(
                Alert.AlertType.INFORMATION,
                "Berhasil",
                "Data barang berhasil disimpan ke toko."
        );
    }

    private void resetForm() {
        view.isiForm(pembeliAktif.getnamaPembeli());
        view.setStatus("Form telah direset ke kondisi awal.");
    }

    private void layaniPembeli() {
        String namaPembeli = view.getPembeliInput().trim();
        if (namaPembeli.isEmpty()) {
            view.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Validasi Pembeli",
                    "Nama pembeli tidak boleh kosong."
            );
            view.setStatus("Gagal: nama pembeli kosong.");
            return;
        }

        pembeliAktif = new Pembeli(namaPembeli);
        perbaruiInformasi();
        view.setStatus("Pembeli aktif diatur ke " + pembeliAktif.getnamaPembeli() + ".");
        view.appendOutput(toko.namaToko + " melayani " + pembeliAktif.getnamaPembeli());
    }

    private void jualBarang() {
        String namaCari = view.getNamaInput().trim();
        String jumlahText = view.getStokInput().trim();

        if (namaCari.isEmpty() || jumlahText.isEmpty()) {
            view.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Validasi Penjualan",
                    "Isi Nama Barang dan Stok / Jumlah untuk melakukan penjualan."
            );
            view.setStatus("Gagal: nama barang atau jumlah beli kosong.");
            return;
        }

        try {
            int jumlah = Integer.parseInt(jumlahText);
            Barang target = cariBarang(namaCari);
            if (target == null) {
                view.tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Barang Tidak Ditemukan",
                        "Barang '" + namaCari + "' tidak ada di daftar toko."
                );
                view.setStatus("Gagal: barang tidak ditemukan.");
                return;
            }

            String namaPembeli = view.getPembeliInput().trim();
            if (!namaPembeli.isEmpty()) {
                pembeliAktif = new Pembeli(namaPembeli);
            }

            toko.layaniPembeli(pembeliAktif);
            toko.jualBarang(target, jumlah);
            perbaruiInformasi();

            int subtotal = target.getharga() * jumlah;
            view.setStatus("Penjualan " + jumlah + "x " + target.getnamaBarang() + " berhasil.");
            view.appendOutput(
                    "Transaksi berhasil untuk " + pembeliAktif.getnamaPembeli()
                    + ": " + jumlah + "x " + target.getnamaBarang()
                    + " | Total: Rp" + subtotal
                    + " | Sisa stok: " + target.getstok()
            );

            view.tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Transaksi Berhasil",
                    "Berhasil menjual " + jumlah + " " + target.getnamaBarang() + "."
            );
        } catch (NumberFormatException ex) {
            view.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Input Jumlah Tidak Valid",
                    "Jumlah pembelian harus berupa bilangan bulat."
            );
            view.setStatus("Gagal: jumlah beli bukan angka bulat.");
            view.appendOutput("Input jumlah tidak valid: Masukkan angka bulat pada kolom Stok / Jumlah.");
        } catch (StokTidakValidException ex) {
            view.tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Stok Tidak Valid",
                    ex.getMessage()
            );
            view.setStatus("Gagal: " + ex.getMessage());
            view.appendOutput("Gagal menjual barang: " + ex.getMessage());
        } finally {
            view.appendOutput("Proses penjualan selesai.");
        }
    }

    private void tampilkanDaftarBarang() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== DAFTAR BARANG DI ").append(toko.namaToko.toUpperCase()).append(" ===\n");
        for (Barang b : toko.getDaftarBarang()) {
            String kategori = (b instanceof BarangKadaluarsa bk)
                    ? "Kadaluarsa (" + bk.getTanggalKadaluarsa() + ")"
                    : "Non-Kadaluarsa";
            sb.append("- ").append(b.getnamaBarang())
                    .append(" | Stok: ").append(b.getstok())
                    .append(" | Harga: Rp").append(b.getharga())
                    .append(" | ").append(kategori).append("\n");
        }
        view.appendOutput(sb.toString().trim());
    }

    private void tampilkanRingkasanAwal() {
        view.appendOutput("=== SELAMAT DATANG DI MANAJEMEN TOKO SEMBAKO CHESAK ===");
        view.appendOutput("Toko: " + toko.namaToko + " | Alamat: " + toko.alamat + " | Pemilik: " + toko.pemilik);
        toko.tampilkanIzin();
    }

    private Barang cariBarang(String nama) {
        for (Barang b : toko.getDaftarBarang()) {
            if (b.getnamaBarang().equalsIgnoreCase(nama)) {
                return b;
            }
        }
        return null;
    }
}