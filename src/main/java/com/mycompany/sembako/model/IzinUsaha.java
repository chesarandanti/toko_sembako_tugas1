/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sembako.model;

public class IzinUsaha {
    private String nomorIzin;
 
    public IzinUsaha(String nomorIzin) {
        this.nomorIzin = nomorIzin;
        System.out.println("Izin usaha dengan nomor " + nomorIzin + " diterbitkan.");
    }
 
    public String getNomorIzin() {
        return nomorIzin;
    }
 
    public void tampilkanIzin() {
        System.out.println("=== Izin Usaha ===");
        System.out.println("Nomor: " + nomorIzin);
    }
}
 