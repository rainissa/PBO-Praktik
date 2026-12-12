package perkuliahan.templatemethod;

/**
 * TEMPLATE METHOD PATTERN - Concrete Class (Mata Kuliah Teori)
 * Bobot: UTS 30%, UAS 40%, Tugas 30%
 */
public class EvaluasiTeori extends EvaluasiMataKuliah {

    @Override
    protected double hitungSkorAkhir(double uts, double uas, double tugas) {
        return (0.30 * uts) + (0.40 * uas) + (0.30 * tugas);
    }

    @Override
    protected String getJenisKelas() {
        return "TEORI";
    }
}
