public class MathOperationPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Matematika
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk berlatih
         * operator aritmatika dan memahami berbagai operasi numerik.
         */

        // ===== OPERATOR ARITMATIKA DASAR =====
        System.out.println("=== OPERATOR ARITMATIKA DASAR ===");

        // Latihan 1: Berlatih operasi aritmatika dasar
        // - Deklarasikan dua integer: num1 = 25, num2 = 4
        int num1 = 25;
        int num2 = 4;
        System.out.println("num1 = " + num1 + " num = " + num2);

        // - Hitung dan simpan hasil penjumlahan num1 dan num2
        int penjumlahan = num1 + num2;

        // - Hitung dan simpan hasil pengurangan num1 dan num2
        int pengurangan = num1 - num2;

        // - Hitung dan simpan hasil perkalian num1 dan num2
        int perkalian = num1 * num2;

        // - Hitung dan simpan hasil pembagian num1 dibagi num2 (pembagian integer)
        int pembagian = num1 / num2;

        // - Hitung dan simpan sisa bagi num1 dibagi num2 (modulus)
        int Modulus = num1 % num2;

        // - Print semua hasil dengan label yang deskriptif
        System.out.println("hasil penjumlahan = " + penjumlahan);
        System.out.println("hasil pengurangan = " + pengurangan);
        System.out.println("hasil perkalian = " + perkalian);
        System.out.println("hasil pembagian = " + pembagian);
        System.out.println("hasil sisa bagi = " + Modulus);

        // ===== PEMBAGIAN INTEGER VS FLOATING-POINT =====
        System.out.println("\\n=== PEMBAGIAN INTEGER VS FLOATING-POINT ===");

        // Latihan 2: Jelajahi berbagai jenis pembagian
        // - Lakukan pembagian integer: 17 / 5 dan simpan hasilnya
        int a = 17;
        int b = 5;
        int pembagianInteger = a / b;

        // - Lakukan pembagian floating-point: 17.0 / 5 dan simpan hasilnya
        float x = 17;
        int d = 5;
        float pembagianFloatingPoint = x / d;

        // - Konversi integer ke double sebelum pembagian: (double)17 / 5 dan simpan hasilnya
        int e = 17;
        double g = (double) e;
        double konversiIntegerKeDoubleSebelumPembagian = g / e;

        // - Print ketiga hasil pembagian dan amati perbedaannya
        System.out.println("Pembagian integer = " + pembagianInteger);
        System.out.println("Pembagian floating point = " + pembagianFloatingPoint);
        System.out.println("Konversi integer ke double sebelum pembagian = " + konversiIntegerKeDoubleSebelumPembagian);

        // ===== KALKULASI PRAKTIS =====
        System.out.println("\\n=== KALKULASI PRAKTIS ===");

        // Latihan 3: Selesaikan masalah dunia nyata menggunakan operator aritmatika
        // - Hitung luas persegi panjang dengan panjang 12.5 dan lebar 8.3
        float panjang = 12.5f;
        float lebar = 8.3f;
        double luasPersegiPanjang = panjang * lebar;

        // - Hitung keliling persegi panjang yang sama
        double kelilingPersegiPanjang = 2 * luasPersegiPanjang;

        // - Hitung total harga: 3 barang dengan harga $15.99 masing-masing, dengan pajak 8%
        float barang = 15.99f;
        float pajak = barang * 0.008f;
        double total = (barang + pajak) * 3;

        // - Konversi suhu dari Celsius ke Fahrenheit menggunakan rumus: F = (C * 9/5) + 32
        // Gunakan Celsius = 25
        int c = 25;
        int f = (c * 9/5) + 32;
        double fahrenheit = (double) f;

        // - Hitung berapa minggu penuh dalam 50 hari dan berapa hari sisanya
        int totalHari = 50;
        int jumlahHariPerMinggu = 7;
        int totalMinggu = totalHari / jumlahHariPerMinggu;
        int sisaHari = totalHari % jumlahHariPerMinggu;
        System.out.println("jumlah minggu penuh dalam 50 hari adalah " + totalMinggu);
        System.out.println("sisa hari nya adalah " + sisaHari);

        // - Print semua kalkulasi dengan label dan format yang sesuai
        System.out.println("Luas persegi panjang = " + luasPersegiPanjang);
        System.out.println("total harga = " + total);
        System.out.println("Konversi suhu dari celcius ke fahrenheit = " + fahrenheit);

        // ===== KALKULASI KOMPLEKS =====
        System.out.println("\\n=== KALKULASI KOMPLEKS ===");

        // Latihan 4: Berlatih ekspresi matematika yang kompleks
        // - Hitung jarak menggunakan rumus: jarak = kecepatan * waktu
        // Gunakan kecepatan = 65.5 km/jam dan waktu = 2.75 jam
        float kecepatan = 65.5f;
        float waktu = 2.75f;
        double jarak = kecepatan * waktu;


        // - Hitung bunga majemuk menggunakan rumus sederhana: jumlah = pokok * (1 + suku_bunga) ^ waktu
        // Gunakan Math.pow() untuk perpangkatan
        // pokok = 1000, suku_bunga = 0.05 (5%), waktu = 3 tahun
        int pokok = 1000;
        float suku_bunga = 0.05f;
        int waktu1 = 3;
        double jumlah = pokok * Math.pow((1 + suku_bunga),waktu1);

        // - Hitung rata-rata dari lima nilai ujian: 85, 92, 78, 96, 88
        int nilaiUjian1 = 85;
        int nilaiUjian2 = 92;
        int nilaiUjian3 = 78;
        int nilaiUjian4 = 96;
        int nilaiUjian5 = 88;
        double ratarata = (nilaiUjian1 + nilaiUjian2 + nilaiUjian3 + nilaiUjian4 + nilaiUjian5)/5;

        // - Print semua hasil dengan format yang proper (pertimbangkan menggunakan String.format())
        System.out.println(String.format("Jarak yang ditempuh = ", jarak));
        System.out.println(String.format("Jumlah setelah bunga majemuk = ", jumlah));
        System.out.println(String.format("Rata-rata nilai ujian dari lima nilai adalah ", ratarata));
    }
}
