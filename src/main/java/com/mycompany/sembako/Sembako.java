package com.mycompany.sembako;

public class Sembako {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("    MANAJEMEN TOKO SEMBAKO CHESAK    ");
        System.out.println("========================================");
        
        Toko tokoSaya = new Toko(
                "Toko Adipura",
                "Karang Asem",
                "Chesuy",
                "IUMK-2026-001"
        );
        
        tokoSaya.tampilkanInfo();
        tokoSaya.tampilkanIzin();
        System.out.println();
        
        Barang[] daftarBarang = new Barang[2];
        daftarBarang[0] = new NonKadaluarsa("Beras", 50, 17000);
        daftarBarang[1] = new BarangKadaluarsa("Tepung Terigu", 50, 14000, "25-12-2026");
        
        System.out.println("===== DATA BARANG YANG DI CHECK OUT ====");
        
        for (Barang b : daftarBarang) {
            b.tampilkanInfo();
            System.out.println("----------------------------------------");
        }
 
        for (Barang b : daftarBarang) {
            tokoSaya.tambahBarang(b);
        }
        tokoSaya.tampilkanDaftarBarang();
        System.out.println();
 
        Pembeli pembeli = new Pembeli("Budi");
        tokoSaya.layaniPembeli(pembeli);
        System.out.println();
 
        try {
            tokoSaya.jualBarang(daftarBarang[0], 10); 
            tokoSaya.jualBarang(daftarBarang[1], 100); 
        } catch (StokTidakValidException e) {
            System.out.println("Gagal menjual barang: " + e.getMessage());
        } finally {
            System.out.println("Proses penjualan selesai.");
        }
    }
}