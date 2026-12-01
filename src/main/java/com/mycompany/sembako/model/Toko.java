package com.mycompany.sembako.model;

import java.util.ArrayList;
import java.util.List;

public class Toko {

    public String namaToko;
    public String alamat;
    public String pemilik;
    private final IzinUsaha izinUsaha;
    private final List<Barang> daftarBarang;

    public Toko(String namaToko, String alamat, String pemilik, String nomorIzin) {
        this.namaToko = namaToko;
        this.alamat = alamat;
        this.pemilik = pemilik;
        this.izinUsaha = new IzinUsaha(nomorIzin);
        this.daftarBarang = new ArrayList<>();
    }

    public String getNamaToko() {
        return namaToko;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getPemilik() {
        return pemilik;
    }

    public List<Barang> getDaftarBarang() {
        return daftarBarang;
    }

    public void tambahBarang(Barang barang) {
        if (barang != null) {
            daftarBarang.add(barang);
        }
    }

    public void layaniPembeli(Pembeli pembeli) {
        if (pembeli != null) {
            System.out.println(namaToko + " sedang melayani pembeli: " + pembeli.getnamaPembeli());
        }
    }

    public void jualBarang(Barang barang, int jumlah) throws StokTidakValidException {
        if (barang == null) {
            throw new StokTidakValidException("Barang tidak boleh kosong.");
        }
        if (jumlah <= 0) {
            throw new StokTidakValidException("Jumlah beli harus lebih dari 0.");
        }
        int stokSaatIni = barang.getstok();
        if (jumlah > stokSaatIni) {
            throw new StokTidakValidException(
                    "Stok " + barang.getnamaBarang() + " tidak mencukupi (tersedia: "
                    + stokSaatIni + ", diminta: " + jumlah + ")."
            );
        }
        barang.setstok(stokSaatIni - jumlah);
    }

    public void tampilkanIzin() {
        if (izinUsaha != null) {
            System.out.println("Izin Usaha: " + izinUsaha.toString());
        }
    }
}