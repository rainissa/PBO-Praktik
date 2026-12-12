package perkuliahan.templatemethod;

/**
 * TEMPLATE METHOD PATTERN - Concrete Class (Mata Kuliah Praktikum)
 * Bobot: Proyek 60%, Laporan 25%, Kehadiran 15%
 */
public class EvaluasiPraktikum extends EvaluasiMataKuliah {

    @Override
    protected double hitungSkorAkhir(double proyek, double laporan, double kehadiran) {
        return (0.60 * proyek) + (0.25 * laporan) + (0.15 * kehadiran);
    }

    @Override
    protected String getJenisKelas() {
        return "PRAKTIKUM";
    }
}
