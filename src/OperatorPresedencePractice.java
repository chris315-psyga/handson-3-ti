public class OperatorPresedencePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operator Precedence
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * operator precedence, associativity, dan cara mengontrol urutan evaluasi.
         */

        // ===== PRECEDENCE OPERATOR ARITMATIKA =====
        System.out.println("=== PRECEDENCE OPERATOR ARITMATIKA ===");

        // Latihan 1: Precedence aritmatika dasar
        // - Buat variabel: a = 10, b = 5, c = 2
        int a = 10;
        int b = 5;
        int c = 2;

        // - Hitung hasil dari: a + b * c
        // - Prediksi hasilnya terlebih dahulu, lalu hitung dan print
        // prediksi hasil = 20
        System.out.println("a + b * c = " + (a + b * c));
        // - Tambahkan komentar dengan prediksi vs hasil aktual
        // prediksi hasil dengan hasil aktual sudah sesuai yakni 20.

        // - Hitung hasil dari: (a + b) * c
        System.out.println("(a + b) * c = " + ((a + b) * c));
        // - Bandingkan dengan hasil sebelumnya
        // hasil sebelumnya 20 karena perkalian dulu yang didahulukan baru kemudian penjumlahan. sementara pada bagian yang ini karena ada tanda kurung () pada penjumlahan sehingga penjumlahan dulu yang dihitung baru kemudian perkalian.

        // - Hitung hasil dari: a * b + c / 2
        System.out.println("a * b + c / 2 = " + (a * b + c / 2));
        // - Jelaskan urutan operasi dalam komentar
        // karena disini ada perkalian dan pembagian jadi bisa diantara keduanya dulu yang dihitung. setelah menghitung hasil pada bagian perkalian dan pembagian maka barulah hasil dari kedua bagian tersebut dijumlahkan.

        // - Hitung hasil dari: a / b + c * 2
        System.out.println("a / b + c * 2 = " + (a / b + c * 2));
        // - Tunjukkan evaluasi step-by-step dalam komentar
        // bagian pertama yang dikerjakan bisa a / b ataupun c * 2
        // setelah perkalian dan pembagian mendapatkan jumlahnya masing masing maka jumlahkan keduanya.

        // ===== PRECEDENCE PERBANDINGAN DAN ARITMATIKA =====
        System.out.println("\\n=== PRECEDENCE PERBANDINGAN DAN ARITMATIKA ===");

        // Latihan 2: Mencampur operator aritmatika dan perbandingan
        // - Buat variabel: x = 15, y = 10, z = 20
        int x = 15;
        int y= 10;
        int z = 20;

        // - Evaluasi: x + y > z - 5
        // - Uraikan urutan evaluasi dalam komentar
        System.out.println(x + y > z - 5);
        // lakukan penjumlahan terhadap x + y dan pengurangan terhadap z - 5. setelah keduanya mendapatakan hasil maka bandingkan kedua hasil dan jadinya true.

        // - Evaluasi: x > y + z / 4
        System.out.println(x > y + z / 4);
        // - Jelaskan operasi mana yang terjadi lebih dulu
        // yang terjadi lebih dulu adalah pembagian yakni z / 4. kemudian hasil pembagiannya ditambah dengan y. setelah itu baru dibandingkan dengan x.

        // - Evaluasi: (x + y) > (z - 5) && x < z
        System.out.println((x + y) > (z - 5) && x < z);
        // - Tunjukkan bagaimana tanda kurung mengubah evaluasi
        // apabila dengan menggunakan tanda kurung maka :
        // dihitung dulu penjumlahan dan pengurangan yang berada di dalam tanda kurung. (15 + 10) = 25, (20 - 5) = 15
        // kemudian bandingkan hasil penjumlahan dan pengurangannya tadi sehingga menghasilkan 25 > 15 = true.
        // bandingkan x < z = 15 < 20 = true
        // true && true = true

        // - Buat ekspresi kompleks: x * 2 + y > z && y < x + 5
        // - Prediksi hasilnya, lalu verifikasi
        // prediksi hasil = false
        System.out.println(x * 2 + y > z && y < x + 5);

        // ===== PRECEDENCE OPERATOR LOGIKA =====
        System.out.println("\\n=== PRECEDENCE OPERATOR LOGIKA ===");

        // Latihan 3: Memahami precedence operator logika
        // - Buat variabel boolean: p = true, q = false, r = true
        boolean p = true;
        boolean q = false;
        boolean r = true;

        // - Evaluasi: p && q || r
        System.out.println(p && q || r);
        // - Jelaskan mengapa && memiliki precedence lebih tinggi dari ||
        // karena && memang memiliki precedence (tingkat prioritas) yang lebih tinggi dari || sehingga pada bagian p && q dihitung lebih dulu

        // - Evaluasi: p || q && r
        System.out.println(p || q && r);
        // - Bandingkan dengan hasil sebelumnya
        //hasilnya itu sama sama true namun cara evalusianya berbeda yakni pada p && q || r itu yang dihitung dulu adalah p && q. sementara pada p || q && r yang dhitung dulu itu yang q && r.

        // - Evaluasi: !p && q || r
        System.out.println(!p && q || r);
        // - Tunjukkan bagaimana NOT (!) memiliki precedence tertinggi
        // ! memiliki precedence tertinggi sehingga dijalankan terlebih dahulu kemudian baru && lalu terakhir ||

        // - Gunakan tanda kurung untuk mengubah evaluasi: p && (q || r)
        System.out.println(p && (q || r));
        // - Bandingkan dengan p && q || r
        // pada p && q || r = (true && false) || true = false || true = true
        // kalau yang p && (q || r) = true && (false || true) = true && true = true

        // ===== TIPE OPERATOR CAMPURAN =====
        System.out.println("\\n=== TIPE OPERATOR CAMPURAN ===");

        // Latihan 4: Menggabungkan operator aritmatika, perbandingan, dan logika
        // - Buat variabel: num1 = 25, num2 = 15, num3 = 30
        int num1 = 25;
        int num2 = 15;
        int num3 = 30;

        // - Evaluasi: num1 > num2 + 5 && num3 / 2 < num1
        System.out.println(num1 > num2 + 5 && num3 / 2 < num1);
        // - Uraikan urutan evaluasi lengkap
        // yang pertama dikerjakan dulu adalah yang num2 + 5 = 20.
        // kemudian yang num1 > num2 + 5 = 25 > 20 = true
        //kemudian yang num3 / 2 < num1 = 15 < 25 = true
        // dan terakhir yang bagian true && true = true

        // - Evaluasi: num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10
        System.out.println(num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10);
        // - Tunjukkan evaluasi step-by-step
        // yang pertama adalah yang num1 + num2 = 40
        // kemudian bandingkan 40 > 30 = true
        // kemudian kerjakan yang num3 - num1 = 5
        // kemudian bandingkan 5 < 10 = true
        // bandingkan num2 > 10 = 15 > 10 = true
        // selanjutnya true || true && true
        // kerjakan yang && karena & memiliki precedence yang lebih tinggi jadinya true || (true && true)
        // kemudian yang terakhir true || true = true

        // - Gunakan tanda kurung untuk memaksa evaluasi berbeda: (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10
        System.out.println((num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10);
        // - Bandingkan hasil dan jelaskan perbedaannya
        // kalau pakai yang tanpa kurung jadinya sepeti ini = true || (true && true) = true
        // kalau pakai kurung jadinya seperti ini = (true || true) && true = true
        // kalau nggak pakai kurung maka yang && dievaluasi dulu kemudian baru yang ||. sementara kalau pakai kurung maka yang || dievaluasi dulu baru kemudian hasilnya dibandingkan dengan num2 > 10

        // ===== UNARY OPERATORS DAN PRECEDENCE =====
        System.out.println("\\n=== UNARY OPERATORS DAN PRECEDENCE ===");

        // Latihan 5: Unary operators dengan operasi lain
        // - Buat variabel: value = 8
        int value = 8;

        // - Evaluasi: ++value * 2
        System.out.println(++value * 2);
        // - Jelaskan operasi mana yang terjadi lebih dulu
        // operasi yang terjadi dulu adalah increment kemudian baru perkalian.

        // - Reset value ke 8, lalu evaluasi: value++ * 2
        value = 8;
        System.out.println(value++ * 2);
        // - Bandingkan dengan hasil sebelumnya
        // ++value * 2 = 18
        // value++ * 2 = 16

        // - Reset value ke 8, lalu evaluasi: 2 * ++value
        value = 8;
        System.out.println(2 * ++ value);
        // - Amati urutan evaluasi
        // yang ++value dievaluasi dulu baru perkalian

        // - Reset value ke 8, lalu evaluasi: -value + 10
        value = 8;
        System.out.println(-value + 10);
        // - Tunjukkan bagaimana unary minus memiliki precedence tinggi
        // uanry minus itu punya precedence yang lebih tinggi daripada penjumlahan.

        // ===== PRECEDENCE OPERATOR ASSIGNMENT =====
        System.out.println("\\n=== PRECEDENCE OPERATOR ASSIGNMENT ===");

        // Latihan 6: Operator assignment dan precedence
        // - Buat variabel: a = 5, b = 10
        int A = 5;
        int B = 10;

        // - Evaluasi dan jelaskan: a += b * 2
        System.out.println(A += B * 2);
        // - Tunjukkan bahwa aritmatika terjadi sebelum assignment

        // - Reset a ke 5, lalu evaluasi: a *= b + 3
        A = 5;
        System.out.println(A *= B + 3);
        // - Jelaskan urutan evaluasi

        // - Evaluasi: a = b > 5 ? b * 2 : b / 2
        System.out.println(A = B > 5 ? b * 2 : b / 2);
        // - Tunjukkan bagaimana ternary operator bekerja dengan assignment

        // ===== TANDA KURUNG DAN OVERRIDE PRECEDENCE =====
        System.out.println("\\n=== TANDA KURUNG DAN OVERRIDE PRECEDENCE ===");

        // Latihan 7: Menggunakan tanda kurung untuk mengontrol evaluasi
        // - Buat variabel: a = 8, b = 4, c = 2, d = 6
        int aA = 8;
        int bB = 4;
        int cC = 2;
        int dD = 6;

        // - Bandingkan hasil dari: a + b * c - d dan (a + b) * (c - d)
        System.out.println(aA + bB * cC);
        System.out.println(+ (aA + bB) * (cC - dD));
        // - Tunjukkan langkah kalkulasi untuk keduanya

        // - Bandingkan hasil dari: a > b && c < d || a == b dan a > b && (c < d || a == b)
        // - Jelaskan bagaimana tanda kurung mengubah logika

        // - Buat ekspresi nested kompleks menggunakan beberapa level tanda kurung
        // - Contoh: ((a + b) * c) / (d - 2) > (a - b)
        // - Tunjukkan evaluasi step-by-step
    }
}
