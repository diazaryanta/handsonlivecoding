package org.example;

public class IfElse
{
    public static void main(String[] args)
    {
        System.out.println("==== Sistem Parkir Mall ====");
        String jenisKendaraan = "Motor";
        int lamaParkir = 3;

        int biayaTotal = 0;
        int biayaJamPertama = 0;
        int biayaJamBerikutnya = 0;

        if (jenisKendaraan.equalsIgnoreCase("Motor"))
        {
            biayaJamPertama = 2000;
            biayaJamBerikutnya = 1000;
            biayaTotal = biayaJamPertama + (lamaParkir - 1) * biayaJamBerikutnya;
        } else if (jenisKendaraan.equalsIgnoreCase("Mobil")) {
            biayaJamPertama = 5000;
            biayaJamBerikutnya = 2000;
            biayaTotal = biayaJamPertama + (lamaParkir - 1) * biayaJamBerikutnya;
        } else if (jenisKendaraan.equalsIgnoreCase("Truk")) {
            biayaJamPertama = 10000;
            biayaJamBerikutnya = 3000;
            biayaTotal = biayaJamPertama + (lamaParkir - 1) * biayaJamBerikutnya;
        } else {
            System.out.println("Kendaraan tidak valid");
            return; // Keluar dari program jika kendaraan tidak dikenal
        }

        System.out.println("Jenis Kendaraan: " + jenisKendaraan);
        System.out.println("Lama Parkir: " + lamaParkir + " jam");
        System.out.println("\nPerhitungan:");
        System.out.println("- Jam pertama: Rp " + biayaJamPertama);
        System.out.println("- " + (lamaParkir - 1) + " jam berikutnya: Rp " + ((lamaParkir - 1) * biayaJamBerikutnya));
        System.out.println("------------------------------");
        System.out.println("Total Biaya: Rp " + biayaTotal);
    }
}
