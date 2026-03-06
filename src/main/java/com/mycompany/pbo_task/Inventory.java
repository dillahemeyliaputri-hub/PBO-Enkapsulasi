/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_task;

/**
 *
 * @author User
 */
import java.util.ArrayList;

public class Inventory {

    private ArrayList<Produk> daftar = new ArrayList<>();

    // tambah produk
    public void tambahProduk(Produk p) {
        daftar.add(p);
    }

    // cek stok
    public void cekStok() {
        for (Produk p : daftar) {
            p.tampilkan();
            System.out.println("-----");
        }
    }

    // kurangi stok
    public void kurangiStok(String nama, int jumlah) {
        for (Produk p : daftar) {
            if (p.getNama().equals(nama)) {
                int stokBaru = p.getStok() - jumlah;
                p.setStok(stokBaru);
            }
        }
    }

    // update stok
    public void updateStok(String nama, int stokBaru) {
        for (Produk p : daftar) {
            if (p.getNama().equals(nama)) {
                p.setStok(stokBaru);
            }
        }
    }
}









