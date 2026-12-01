package com.mycompany.sembako;

import java.util.ArrayList;
import java.util.List;
 
public class Toko {
    String namaToko;
    String alamat;
    String pemilik;
 
    private final IzinUsaha izinUsaha;
 
    private List<Barang> daftarBarang;
    
    public Toko(String namaToko, String alamat, String pemilik, String nomorIzin){
        this.namaToko = namaToko;
        this.alamat = alamat;
        this.pemilik = pemilik;
        this.izinUsaha = new IzinUsaha(nomorIzin); 
        this.daftarBarang = new ArrayList<>();
    }
    
    public void tampilkanInfo(){
        System.out.println(" Nama Toko  : " + namaToko);
        System.out.println(" Alamat     : " + alamat);
        System.out.println(" Pemilik    : " + pemilik);
    }
 
    public void tampilkanIzin() {
        izinUsaha.tampilkanIzin();
    }
 
    public void tambahBarang(Barang barang) {
        daftarBarang.add(barang);
    }
 
    public void tampilkanDaftarBarang() {
        System.out.println("Daftar barang yang dijual di " + namaToko + ":");
        for (Barang b : daftarBarang) {
            System.out.println("- " + b.getnamaBarang() + " (stok: " + b.getstok() + ")");
        }
    }
 
    public void layaniPembeli(Pembeli pembeli) {
        System.out.println(namaToko + " melayani " + pembeli.getnamaPembeli());
    }
 
    public void jualBarang(Barang barang, int jumlah) throws StokTidakValidException {
        barang.kurangiStok(jumlah);
        System.out.println(namaToko + " menjual " + jumlah + " " + barang.getnamaBarang()
                + " (sisa stok: " + barang.getstok() + ")");
    }
    
    public List<Barang> getDaftarBarang() {
    return daftarBarang;
}

}
