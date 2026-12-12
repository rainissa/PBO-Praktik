package perkuliahan.templatemethod;

import perkuliahan.model.Mahasiswa;
import perkuliahan.model.MataKuliah;

/**
 * TEMPLATE METHOD PATTERN - Abstract Class
 *
 * Problem : Alur penilaian mata kuliah Teori dan Praktikum sama
 *           (hitung skor akhir -> konversi huruf -> tentukan lulus/mengulang),
 *           tetapi bobot komponen penilaiannya berbeda.
 * Solution: Kerangka alur dikunci di method final evaluasi(), sedangkan
 *           rumus perhitungan skor didelegasikan ke subclass.
 */
public abstract class EvaluasiMataKuliah {

    // Template Method: alur yang tidak boleh diubah urutannya oleh subclass
    public final void evaluasi(Mahasiswa mhs, MataKuliah mk, double nilai1, double nilai2, double nilai3) {
        double skorAkhir = hitungSkorAkhir(nilai1, nilai2, nilai3);
        String huruf = konversiHuruf(skorAkhir);
        String status = skorAkhir >= 60.0 ? "LULUS" : "MENGULANG";

        System.out.printf("  [%s] %s - %s: Skor %.1f | Huruf %s | Status: %s%n", getJenisKelas(), mhs.getNama(), mk.getNama(), skorAkhir, huruf, status);
    }

    // Langkah yang wajib diisi berbeda oleh masing-masing jenis mata kuliah
    protected abstract double hitungSkorAkhir(double nilai1, double nilai2, double nilai3);
    protected abstract String getJenisKelas();

    // Langkah standar yang berlaku sama untuk semua mata kuliah
    private String konversiHuruf(double n) {
        if (n >= 85) return "A";
        if (n >= 75) return "B";
        if (n >= 60) return "C";
        if (n >= 50) return "D";
        return "E";
    }
}
