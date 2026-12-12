package perkuliahan.state;

import perkuliahan.model.MataKuliah;

/**
 * STATE PATTERN - Concrete State (DISETUJUI)
 */
public class StatusDisetujui implements StatusKrs {

    @Override
    public String getNamaStatus() { return "DISETUJUI"; }

    @Override
    public void tambahMatkul(KrsMahasiswa krs, MataKuliah mk) {
        System.out.println("  [!] Terkunci: KRS sudah disetujui, perubahan mata kuliah tidak diizinkan.");
    }

    @Override
    public void ajukan(KrsMahasiswa krs) {
        System.out.println("  [!] KRS sudah disetujui.");
    }

    @Override
    public void setujui(KrsMahasiswa krs) {
        System.out.println("  [!] KRS sudah dalam status DISETUJUI.");
    }

    @Override
    public void revisi(KrsMahasiswa krs) {
        System.out.println("  [!] Ditolak: KRS yang sudah disetujui tidak dapat direvisi.");
    }

    @Override
    public void cetakKrs(KrsMahasiswa krs) {
        System.out.println("  === KARTU RENCANA STUDI (SAH) - " + krs.getMahasiswa().getNama() + " ===");
        int totalSks = 0;
        for (MataKuliah mk : krs.getDaftarMatkul()) {
            System.out.println("    - " + mk.getKode() + " | " + mk.getNama() + " (" + mk.getSks() + " SKS)");
            totalSks += mk.getSks();
        }
        System.out.println("    Total SKS Diambil: " + totalSks + " SKS");
    }
}
