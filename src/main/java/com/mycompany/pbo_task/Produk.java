/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_task;

/**
 *
 * @author User
 */
public class Produk {

    private String nama;
    private int stok;
    
    // Constructor 
    public Produk(String nama, int stok) {
        this.nama = nama;
        this.stok = stok;
    }

    // getter
    public String getNama() {
        return nama;
    }

    public int getStok() {
        return stok;
    }

     // setter
    public void setStok(int stok) {
        if (stok >= 0) {
            this.stok = stok;
        }
    }

    // tampilkan produk
    public void tampilkan() {
        System.out.println("Nama Produk: " + nama);
        System.out.println("Stok: " + stok);
    }
}