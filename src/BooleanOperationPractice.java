public class BooleanOperationPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Boolean
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * operator boolean, operasi logika, dan evaluasi short-circuit.
         */

        // ===== OPERATOR BOOLEAN DASAR =====
        System.out.println("=== OPERATOR BOOLEAN DASAR ===");

        // Latihan 1: Berlatih operator AND (&&)
        // - Buat variabel boolean: isLoggedIn = true, hasPermission = false
        boolean isLoggedIn = true;
        boolean hasPermission = false;

        // - Gunakan operator AND untuk mengecek apakah user bisa akses admin panel (kedua kondisi harus true)
        System.out.println("apakah use bisa akses admin panel" + (true && true));

        // - Test keempat kombinasi operator AND:
        // true && true, true && false, false && true, false && false
        System.out.println("true && true = " + (true && true));
        System.out.println("true && false = " + (true && false));
        System.out.println("false && true = " + (false && true));
        System.out.println("false && false = " + (false && false));

        // Latihan 2: Berlatih operator OR (||)
        // - Buat variabel boolean: isWeekend = false, isHoliday = true
        boolean isWeekend = false;
        boolean isHoliday = true;

        // - Gunakan operator OR untuk mengecek apakah hari libur (salah satu kondisi bisa true)
        System.out.println("apakah hari ini hari libur ? = " + (true || true));

        // - Test keempat kombinasi operator OR:
        // true || true, true || false, false || true, false || false
        System.out.println("true || true = " + (true || true));
        System.out.println("true || false = " + (true || false));
        System.out.println("false || true = " + (false || true));
        System.out.println("false || false = " + (false || !false));

        // Latihan 3: Berlatih operator NOT (!)
        // - Buat variabel boolean: isRaining = true
        boolean isRaining = true;

        // - Gunakan operator NOT untuk membuat variabel 'isSunny'
        boolean isSunny = !isRaining;
        System.out.println("isSunny = " + isSunny);

        // - Terapkan operator NOT dua kali (!(!isRaining)) dan amati hasilnya
        System.out.println("Operator NOT dua kali !! = " + (!(!isRaining)));

        // - Gunakan NOT dengan perbandingan: !(5 > 3) dan jelaskan hasilnya
        System.out.println("perbandingan !(5 > 3) = " + !(5 > 3));
        System.out.println("Hasilnya false walaupun 5 lebih besar dari 3 itu true karena ada tanda not yang dapat membalikkan nilai true menjadi false dan nilai false menjadi true.");

        // ===== EKSPRESI BOOLEAN GABUNGAN =====
        System.out.println("\\n=== EKSPRESI BOOLEAN GABUNGAN ===");

        // Latihan 4: Gabungkan beberapa operator boolean
        // - Buat variabel untuk evaluasi siswa
        // attendanceGood = true, gradesHigh = false, behaviorGood = true
        boolean attendanceGood = true;
        boolean gradesHigh = false;
        boolean behaviorGood = true;

        // - Buat ekspresi untuk "siswa outstanding": attendanceGood && gradesHigh && behaviorGood
        System.out.println("siswa outstanding = " + (attendanceGood && gradesHigh && behaviorGood));

        // - Buat ekspresi untuk "siswa memuaskan": attendanceGood && (gradesHigh || behaviorGood)
        System.out.println("siswa memuaskan = " + (attendanceGood && (gradesHigh || behaviorGood)));

        // - Buat ekspresi untuk "perlu perbaikan": !attendanceGood || !behaviorGood
        System.out.println("perlu perbaikan = " + (!attendanceGood || behaviorGood));

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\\n=== APLIKASI PRAKTIS ===");

        // Latihan 5: Sistem kontrol akses
        // - Buat variabel untuk sistem keamanan
        // hasKeyCard = true, knowsPassword = false, isAuthorizedTime = true, isEmergency = false
        boolean hasKeyCard = true;
        boolean knowsPassword = false;
        boolean isAuthorizedTime = true;
        boolean isEmergency = false;

        // - Buat logika untuk akses normal: hasKeyCard && knowsPassword && isAuthorizedTime
        boolean aksesNormal = hasKeyCard && knowsPassword && isAuthorizedTime;
        System.out.println("akse normal = " + (aksesNormal));

        // - Buat logika untuk akses darurat: isEmergency || (hasKeyCard && isAuthorizedTime)
        boolean aksesDarurat = isEmergency || (hasKeyCard && isAuthorizedTime);
        System.out.println("Akses darurat = " + aksesDarurat);

        // - Buat logika untuk akses ditolak: !(akses normal OR akses darurat)
        System.out.println("akses ditolak = " + !(aksesNormal || aksesDarurat));

        // Latihan 6: Pengambilan keputusan berdasarkan cuaca
        // - Buat variabel kondisi cuaca
        // isRaining = false, isSnowing = true, temperature = -5, isCloudy = true
        boolean isRaining1 = false;
        boolean isSnowing = true;
        int temperature = -5;
        boolean isCloudy = true;

        // - Tentukan apakah cuaca bagus untuk aktivitas outdoor
        // Cuaca bagus: tidak hujan AND tidak salju AND suhu > 0
        System.out.println("Cuaca bagus untuk aktivitas outdor = " + (isRaining1 && !isSnowing && temperature > 0));

        // - Tentukan apakah Anda butuh payung: isRaining OR (isCloudy AND temperature > 20)
        System.out.println("saya butuh payung = " + (isRaining1 || (isCloudy && temperature > 20)));

        // - Tentukan apakah jalan mungkin berbahaya: isSnowing OR (isRaining AND temperature < 5)
        System.out.println("jalan mungkin berbahaya = " + (isSnowing || (isRaining1 && temperature < 5)));

        // ===== EVALUASI SHORT-CIRCUIT =====
        System.out.println("\\n=== EVALUASI SHORT-CIRCUIT ===");

        // Latihan 7: Demonstrasikan perilaku short-circuit dengan AND
        // - Buat variabel: a = 5, b = 0
        int a = 5;
        int b = 0;

        // - Buat ekspresi boolean: (b != 0) && (a / b > 2)
        // Ini TIDAK seharusnya menyebabkan division by zero karena evaluasi short-circuit
        System.out.println(b != 0 && a / b > 2);

        // - Buat ekspresi lain: (b == 0) || (a / b > 2)
        // Ini juga TIDAK seharusnya menyebabkan division by zero karena evaluasi short-
        System.out.println(b == 0 || a / b > 2);

        // - Jelaskan dalam komentar mengapa ekspresi ini aman
        System.out.println("ekspresi ini bisa aman karena && adalah short-circuit AND dan || adalah short-circuit OR yang dimana program java akan mengevaluasi bagian kiri dulu pada kedua ekspresi ini sehingga apabila pada bagian kiri sudah benar maka bagian kanan yang bisa mengakibatkan error tidak perlu untuk di cek lagi.");

        // Latihan 8: Short-circuit dengan pemanggilan method (simulasi)
        // - Buat variabel untuk simulasi operasi mahal
        // expensiveCheck1 = false, expensiveCheck2 = true
        boolean expensiveCheck1 = false;
        boolean expensiveCheck2 = true;

        // - Simulasikan AND short-circuit: expensiveCheck1 && expensiveCheck2
        // Tambahkan komentar tentang "method" mana yang akan dipanggil
        System.out.println("simulasi AND short-circuit = " + (expensiveCheck1 && expensiveCheck2));
        System.out.println("Method expensiveCheck1 dipanggil sementara method expensiveCheck2 tidak dipanggil. karena expensiveCheck1 false maka program java langusung berhenti dan tidak mengecek method expensiveCheck2 dan hasilnya pun false. Hal itu terjadi karena operasi boolean untuk AND apabila sisi kiri yang merupakan bagian pertama dibaca sudah false maka bagian kanan tidak perlu di cek karena jika salah satu sudah false maka hasilnya false. beda ceritanya kalau sisi kiri itu true maka sisi kanan akan dicek untuk menentukan apakah hasil akhirnya true atau false.");

        // - Simulasikan OR short-circuit: expensiveCheck2 || expensiveCheck1
        // Tambahkan komentar tentang "method" mana yang akan dipanggil
        System.out.println("simulasi AND short-circuit = " + (expensiveCheck1 || expensiveCheck2));
        System.out.println("Method expensiveCheck1 dipanggil dan method expensiveCheck2 juga dipanggil. walaupun method expensiveCheck1 false, program java akan tetap mengecek method expensiveCheck2 tetap dicek. Hal ini terjadi karena operasi boolean untuk OR apabila sisi kiri yang merupakan bagian pertama dibaca false maka bagian kanan tetap dicek karena agar hasil akhirnya bisa true maka salah satu sisi harus benar.");
    }
}
