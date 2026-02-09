package org.example;

/*function hitung total*/
public class Function {
    public static void main(String[] args) {
        System.out.println("=== SOAL 1: TOKO BUAH PAK BUDI ===\n");
        hitungTotalBelanja("Apel", 25000, 2.5);
        System.out.println();
        hitungTotalBelanja("Jeruk", 20000, 3.0);
        System.out.println();
        hitungTotalBelanja("Mangga", 30000, 1.5);
    }

    /*parameter yang dipake*/
    public static double hitungTotalBelanja(String namaBuah, int hargaPerKg, double beratKg) {
        /*return double*/
        double totalHarga = hargaPerKg * beratKg;
        System.out.println("Buah: " + namaBuah);
        System.out.println("Harga per kg: Rp " + hargaPerKg);
        System.out.println("Berat: " + beratKg + " kg");
        System.out.println("-------------------------");

 /*buat nampilin total harga*/
 return totalHarga;
    }
}
