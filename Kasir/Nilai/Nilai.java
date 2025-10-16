package com.pertemuan4.Kasir.Nilai;

import java.util.Scanner;

public class Nilai {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in); 

        System.out.println("--- Program Nilai ---");

        System.out.print("Masukkan jumlah Mahasiswa: ");
        int jumlah = scanner.nextInt();

        double[]Nilai = new double[jumlah];

        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan nilai Mahasiswa ke-" + (i + 1) + ": ");
         Nilai[i] = scanner.nextInt();
        }

        // total nilai
        double totalNilai = 0;
        for (int i = 0; i < jumlah; i++) {
            totalNilai += Nilai [i];
        }

        double average = totalNilai / jumlah;

        System.out.println("\n--- NILAI MAHASISWA ---");
        for (int i = 0; i < jumlah; i++) {
            System.out.println("Mahasiswa ke-" + (i + 1) + ": " + Nilai[i]);

            System.out.println("Rata rata:" + average);
            
        }
        
        
        
    }
    
}
