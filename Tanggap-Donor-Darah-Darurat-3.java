interface DapatMendonor {
    void tanggapiPermintaan(String rumahSakit);
    void tampilkanProfil();
}

abstract class Pendonor implements DapatMendonor {
    String nama;
    String golonganDarah;
    String rhesus;
    boolean isTersedia;

    public Pendonor(String nama, String golonganDarah, String rhesus) {
        this.nama = nama;
        this.golonganDarah = golonganDarah;
        this.rhesus = rhesus;
        this.isTersedia = true;
    }

    @Override
    public void tanggapiPermintaan(String rumahSakit) {
        if (isTersedia) {
            this.isTersedia = false;
            System.out.println(nama + " bersedia mendonor di " + rumahSakit);
        } else {
            System.out.println(nama + " sedang tidak tersedia untuk donor.");
        }
    }

    @Override
    public abstract void tampilkanProfil();
}

class PendonorRutin extends Pendonor {
    int jumlahDonor;
    String tanggalDonorTerakhir;

    public PendonorRutin(String nama, String golonganDarah, String rhesus, String tanggalDonorTerakhir, int jumlahDonor) {
        super(nama, golonganDarah, rhesus);
        this.tanggalDonorTerakhir = tanggalDonorTerakhir;
        this.jumlahDonor = jumlahDonor;
    }

    @Override
    public void tampilkanProfil() {
        System.out.println("=== Profil Pendonor Rutin ===");
        System.out.println("Nama           : " + nama);
        System.out.println("Golongan Darah : " + golonganDarah + " (" + rhesus + ")");
        System.out.println("Status         : " + (isTersedia ? "Siap Donor" : "Belum Siap"));
        System.out.println("Donor Terakhir : " + tanggalDonorTerakhir);
        System.out.println("Total Donor    : " + jumlahDonor + " kali");
        System.out.println("-----------------------------");
    }
}

class PendonorBaru extends Pendonor {
    String catatanKesehatan;

    public PendonorBaru(String nama, String golonganDarah, String rhesus, String catatanKesehatan) {
        super(nama, golonganDarah, rhesus);
        this.catatanKesehatan = catatanKesehatan;
    }

    @Override
    public void tampilkanProfil() {
        System.out.println("=== Profil Pendonor Baru ===");
        System.out.println("Nama           : " + nama);
        System.out.println("Golongan Darah : " + golonganDarah + " (" + rhesus + ")");
        System.out.println("Status         : " + (isTersedia ? "Siap Donor" : "Belum Siap"));
        System.out.println("Catatan Medis  : " + catatanKesehatan);
        System.out.println("----------------------------");
    }
}

public class DonorDarahApp {
    public static void main(String[] args) {
        
        Pendonor p1 = new PendonorRutin("Siti Rahma", "O", "Positif", "12 Agustus 2026", 15);
        Pendonor p2 = new PendonorBaru("Budianto", "A", "Negatif", "Pertama kali donor, tensi normal");

        p1.tampilkanProfil();
        p2.tampilkanProfil();
        
        p1.tanggapiPermintaan("RS Kota");
    }
}