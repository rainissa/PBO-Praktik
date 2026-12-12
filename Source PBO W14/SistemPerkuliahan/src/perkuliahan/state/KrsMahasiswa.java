package perkuliahan.state;

import java.util.ArrayList;
import java.util.List;

import perkuliahan.model.Mahasiswa;
import perkuliahan.model.MataKuliah;

/**
 * STATE PATTERN - Context
 */
public class KrsMahasiswa {

    private final Mahasiswa mahasiswa;
    private final List<MataKuliah> daftarMatkul = new ArrayList<>();
    private StatusKrs statusSaatIni;

    public KrsMahasiswa(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
        this.statusSaatIni = new StatusDraft();
    }

    public void setStatus(StatusKrs statusBaru) {
        this.statusSaatIni = statusBaru;
        System.out.println("  [Status KRS " + mahasiswa.getNama() + "] berubah menjadi: "
                + statusBaru.getNamaStatus());
    }

    public void tambahMatkul(MataKuliah mk) { statusSaatIni.tambahMatkul(this, mk); }
    public void ajukan()                     { statusSaatIni.ajukan(this); }
    public void setujui()                    { statusSaatIni.setujui(this); }
    public void revisi()                     { statusSaatIni.revisi(this); }
    public void cetakKrs()                   { statusSaatIni.cetakKrs(this); }

    public Mahasiswa getMahasiswa()            { return mahasiswa; }
    public List<MataKuliah> getDaftarMatkul()  { return daftarMatkul; }
}
