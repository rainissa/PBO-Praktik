package perkuliahan;

import java.util.List;

import perkuliahan.adapter.LayananNilai;
import perkuliahan.adapter.NilaiLamaAdapter;
import perkuliahan.adapter.SistemNilaiLama;
import perkuliahan.model.Mahasiswa;
import perkuliahan.model.MataKuliah;
import perkuliahan.observer.KelasKuliah;
import perkuliahan.observer.LogAkademik;
import perkuliahan.observer.NotifikasiDosenWali;
import perkuliahan.observer.NotifikasiMahasiswa;
import perkuliahan.singleton.DatabaseAkademik;
import perkuliahan.state.KrsMahasiswa;
import perkuliahan.templatemethod.EvaluasiMataKuliah;
import perkuliahan.templatemethod.EvaluasiPraktikum;
import perkuliahan.templatemethod.EvaluasiTeori;

/**
 * Titik masuk program: simulasi alur Sistem Informasi Perkuliahan
 * yang menerapkan Singleton, Adapter, dan Observer.
 */
public class Main {

    public static void main(String[] args) {

        // ===== 1. SINGLETON =====
        System.out.println("=== 1. SINGLETON: DatabaseAkademik ===");
        DatabaseAkademik db1 = DatabaseAkademik.getInstance();
        DatabaseAkademik db2 = DatabaseAkademik.getInstance();   // tidak membuat objek baru
        System.out.println("db1 == db2 ? " + (db1 == db2));

        db1.tambahMahasiswa(new Mahasiswa("2201001", "Andi"));
        db1.tambahMahasiswa(new Mahasiswa("2201002", "Siti"));
        db1.tambahMataKuliah(new MataKuliah("IF201", "Pemrograman Berorientasi Objek", 3));
        db1.tambahMataKuliah(new MataKuliah("IF202", "Basis Data", 3));
        System.out.println("Dibaca dari db2: " + db2.getMahasiswa("2201002").getNama());

        // ===== 2. ADAPTER =====
        System.out.println("\n=== 2. ADAPTER: Sistem Nilai Lama -> KHS ===");
        LayananNilai layananNilai = new NilaiLamaAdapter(new SistemNilaiLama());

        for (String nim : List.of("2201001", "2201002")) {
            Mahasiswa m = db1.getMahasiswa(nim);
            double totalMutu = 0;
            int totalSks = 0;
            System.out.println("KHS " + m.getNama() + " (" + nim + ")");

            for (String kode : List.of("IF201", "IF202")) {
                MataKuliah mk = db1.getMataKuliah(kode);
                String huruf = layananNilai.getNilaiHuruf(nim, kode);
                double bobot = layananNilai.getBobot(nim, kode);
                totalMutu += bobot * mk.getSks();
                totalSks += mk.getSks();
                System.out.printf("  %-32s %d SKS  %s (%.1f)%n", mk.getNama(), mk.getSks(), huruf, bobot);
            }
            System.out.printf("  IPS = %.2f%n", totalMutu / totalSks);
        }

        // ===== 3. OBSERVER =====
        System.out.println("\n=== 3. OBSERVER: Notifikasi Kelas ===");
        KelasKuliah kelasPBO = new KelasKuliah("IF201-A", "Senin 08:00");
        NotifikasiMahasiswa andi = new NotifikasiMahasiswa(db1.getMahasiswa("2201001"));
        NotifikasiMahasiswa siti = new NotifikasiMahasiswa(db1.getMahasiswa("2201002"));

        kelasPBO.attach(andi);
        kelasPBO.attach(siti);
        kelasPBO.attach(new NotifikasiDosenWali("Dr. Budi"));
        kelasPBO.attach(new LogAkademik());

        System.out.println("> Dosen mengubah jadwal:");
        kelasPBO.ubahJadwal("Rabu 13:00");

        System.out.println("> Siti mengundurkan diri (detach), lalu nilai diumumkan:");
        kelasPBO.detach(siti);
        kelasPBO.umumkanNilai();

        // ===== 4. TEMPLATE METHOD  =====
        System.out.println("\n=== 4. TEMPLATE METHOD: Evaluasi Teori vs Praktikum ===");
        EvaluasiMataKuliah evalTeori = new EvaluasiTeori();
        EvaluasiMataKuliah evalPraktikum = new EvaluasiPraktikum();

        evalTeori.evaluasi(db1.getMahasiswa("2201001"), db1.getMataKuliah("IF202"), 80, 85, 90);
        evalPraktikum.evaluasi(db1.getMahasiswa("2201001"), db1.getMataKuliah("IF201"), 55, 60, 70);

        // ===== 5. STATE PATTERN  =====
        System.out.println("\n=== 5. STATE: Siklus Pengisian & Persetujuan KRS ===");
        KrsMahasiswa krsAndi = new KrsMahasiswa(db1.getMahasiswa("2201001"));

        // Fase DRAFT
        krsAndi.tambahMatkul(db1.getMataKuliah("IF201"));
        krsAndi.cetakKrs(); // Ditolak karena masih DRAFT
        krsAndi.ajukan();   // Berubah ke DIAJUKAN

        // Fase DIAJUKAN
        krsAndi.tambahMatkul(db1.getMataKuliah("IF202")); // Ditolak karena sedang diajukan
        krsAndi.revisi();   // Dosen wali minta revisi -> kembali ke DRAFT

        // Kembali ke DRAFT, lengkapi matkul, ajukan ulang, lalu disetujui
        krsAndi.tambahMatkul(db1.getMataKuliah("IF202"));
        krsAndi.ajukan();
        krsAndi.setujui();  // Berubah ke DISETUJUI

        // Fase DISETUJUI
        krsAndi.cetakKrs(); // Berhasil cetak KRS sah
    }
}
