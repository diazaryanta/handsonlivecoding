package org.example;
public class Looping {
    public static void main(String[] args) {
        System.out.println("=== SOAL 2: Kasir Indomaret ===");
        System.out.println("Menghitung Total Penjualan Hari Ini....\n");

        int[] transaksi = {45000, 75000, 30000, 120000, 55000};

        int total = 0;
        for (int i = 0; i < transaksi.length; i++) {
            System.out.println("Transaksi #" + (i + 1) + ": Rp " + transaksi[i]);
            total += transaksi[i];
        }
        //hitung rata rata hari
        double rataRata = (double) total / transaksi.length;
        System.out.println("\n==============================");
        System.out.println("Total Penjualan: Rp " + total);
        System.out.println("Jumlah Transaksi: " + transaksi.length);

        System.out.println("Rata-rata Penjualan: Rp " + (int)rataRata);
    }
}
