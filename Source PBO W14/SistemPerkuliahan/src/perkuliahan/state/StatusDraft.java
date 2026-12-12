package perkuliahan.state;

import perkuliahan.model.MataKuliah;

/**
 * STATE PATTERN - Concrete State (DRAFT)
 */
public class StatusDraft implements StatusKrs {

    @Override
    public String getNamaStatus() { return "DRAFT"; }

    @Override
    public void tambahMatkul(KrsMahasiswa krs, MataKuliah mk) {
        krs.getDaftarMatkul().add(mk);
        System.out.println("  [+] " + krs.getMahasiswa().getNama()
                + " menambahkan matkul: " + mk.getNama() + " (" + mk.getSks() + " SKS)");
    }

    @Override
    public void ajukan(KrsMahasiswa krs) {
        if (krs.getDaftarMatkul().isEmpty()) {
            System.out.println("  [!] Gagal mengajukan: KRS masih kosong.");
            return;
        }
        System.out.println("  [>] " + krs.getMahasiswa().getNama() + " mengajukan KRS ke Dosen Wali.");
        krs.setStatus(new StatusDiajukan());
    }

    @Override
    public void setujui(KrsMahasiswa krs) {
        System.out.println("  [!] Tidak bisa disetujui: KRS masih berstatus DRAFT (belum diajukan).");
    }

    @Override
    public void revisi(KrsMahasiswa krs) {
        System.out.println("  [!] KRS sudah dalam mode DRAFT, silakan langsung diedit.");
    }

    @Override
    public void cetakKrs(KrsMahasiswa krs) {
        System.out.println("  [!] Gagal cetak: KRS belum disetujui Dosen Wali.");
    }
}
