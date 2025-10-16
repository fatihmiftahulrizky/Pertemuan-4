package com.pertemuan4.Kasir;

import java.util.Scanner;

public class Kasir {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in); 

        System.out.println("--- KASIR ---");

        System.out.print("Masukkan nama pembeli: ");
        String nama = scanner.nextLine();
        
        System.out.print("Masukkan produk: ");
        String produk = scanner.nextLine();
        
        System.out.print("Masukkan harga: ");
        float harga = scanner.nextFloat();
        
        System.out.print("Masukkan jumlah : ");
        int jumlah = scanner.nextInt();

        float total = harga * jumlah;

        System.out.println("--------------------");

        System.out.println("Nama: " + nama);
        System.out.println("Produk: " + produk);
        System.out.println("Jumlah: " + jumlah);
        System.out.println("Harga: " + harga);
        System.out.println("Total harga: " + total);
        
    }
}
