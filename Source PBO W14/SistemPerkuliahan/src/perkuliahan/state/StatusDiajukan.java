package perkuliahan.state;

import perkuliahan.model.MataKuliah;

/**
 * STATE PATTERN - Concrete State (DIAJUKAN)
 */
public class StatusDiajukan implements StatusKrs {

    @Override
    public String getNamaStatus() { return "DIAJUKAN"; }

    @Override
    public void tambahMatkul(KrsMahasiswa krs, MataKuliah mk) {
        System.out.println("  [!] Ditolak: KRS sedang menunggu persetujuan Dosen Wali, tidak bisa tambah matkul.");
    }

    @Override
    public void ajukan(KrsMahasiswa krs) {
        System.out.println("  [!] KRS sudah diajukan sebelumnya.");
    }

    @Override
    public void setujui(KrsMahasiswa krs) {
        System.out.println("  [v] Dosen Wali menyetujui KRS " + krs.getMahasiswa().getNama() + ".");
        krs.setStatus(new StatusDisetujui());
    }

    @Override
    public void revisi(KrsMahasiswa krs) {
        System.out.println("  [<] Dosen Wali mengembalikan KRS " + krs.getMahasiswa().getNama() + " untuk direvisi.");
        krs.setStatus(new StatusDraft());
    }

    @Override
    public void cetakKrs(KrsMahasiswa krs) {
        System.out.println("  [!] Gagal cetak: KRS masih menunggu persetujuan Dosen Wali.");
    }
}
