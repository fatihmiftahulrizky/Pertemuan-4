package com.pertemuan4.Kasir.Belanja;

import java.util.ArrayList;
import java.util.Scanner;

public class Belanja {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in); 
        ArrayList<String> daftarbelanja = new ArrayList<>();

        System.out.println("--- Program Nilai ---");
        System.out.println("Ketik nama barang nya, kalo udah selesai ketik 'selesai' ");

        while (true) {
            System.out.print("Masukan nama barang: ");
            String barang = scanner.nextLine();

            {
                if (barang.equalsIgnoreCase
            ("selesai")) 

            break;

            }

            daftarbelanja.add(barang);
            
            for (int i = 0; i < daftarbelanja.size(); i++) {
                System.out.println((i + 1) + "." + daftarbelanja.get(i));
            }
        }

       
    }
    
}
