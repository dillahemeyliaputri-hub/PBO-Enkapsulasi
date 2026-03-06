/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pbo_task;

/**
 *
 * @author User
 */
import java.util.Scanner;

public class Main {
      
    public static void main(String[] args) {

        Inventory inv = new Inventory();
        Scanner input = new Scanner(System.in);

        int pilihan;

        do {
            System.out.println("=== INVENTORY SYSTEM ===");
            System.out.println("1. Tambah Produk");
            System.out.println("2. Lihat Produk");
            System.out.println("3. Update Stok");
            System.out.println("4. Kurangi Stok");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {
                System.out.print("Nama Produk: ");
                String nama = input.nextLine();

                System.out.print("Stok: ");
                int stok = input.nextInt();

                Produk p = new Produk(nama, stok);
                inv.tambahProduk(p);

                System.out.println("Produk berhasil ditambahkan\n");

            } else if (pilihan == 2) {

                inv.cekStok();

            } else if (pilihan == 3) {

                System.out.print("Nama Produk: ");
                String nama = input.nextLine();

                System.out.print("Stok Baru: ");
                int stok = input.nextInt();

                inv.updateStok(nama, stok);

            } else if (pilihan == 4) {

                System.out.print("Nama Produk: ");
                String nama = input.nextLine();

                System.out.print("Jumlah dikurangi: ");
                int jumlah = input.nextInt();

                inv.kurangiStok(nama, jumlah);
            }

        } while (pilihan != 0);

        System.out.println("Program selesai.");
    }
}
       