package perkuliahan.state;

import perkuliahan.model.MataKuliah;

/**
 * STATE PATTERN - State Interface
 */
public interface StatusKrs {
    String getNamaStatus();
    void tambahMatkul(KrsMahasiswa krs, MataKuliah mk);
    void ajukan(KrsMahasiswa krs);
    void setujui(KrsMahasiswa krs);
    void revisi(KrsMahasiswa krs);
    void cetakKrs(KrsMahasiswa krs);
}
