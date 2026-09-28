class Pendonor {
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

    public void tanggapiPermintaan(String rumahSakit) {
        if (isTersedia) {
            this.isTersedia = false;
            System.out.println(nama + " bersedia mendonor di " + rumahSakit);
        } else {
            System.out.println(nama + " sedang tidak tersedia untuk donor.");
        }
    }

    public void tampilkanProfil() {
        System.out.println("Nama           : " + nama);
        System.out.println("Golongan Darah : " + golonganDarah + " (" + rhesus + ")");
        System.out.println("Status         : " + (isTersedia ? "Siap Donor" : "Belum Siap"));
    }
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
        super.tampilkanProfil();
        System.out.println("Donor Terakhir : " + tanggalDonorTerakhir);
        System.out.println("Total Donor    : " + jumlahDonor + " kali");
        System.out.println("-----------------------------");
    }
}

public class DonorDarahApp {
    public static void main(String[] args) {
        PendonorRutin pendonorRutin = new PendonorRutin("Siti Rahma", "O", "Positif", "12 Agustus 2026", 15);

        pendonorRutin.tampilkanProfil();
        
        pendonorRutin.tanggapiPermintaan("RSUD Kota");
        
        System.out.println();
        pendonorRutin.tampilkanProfil();
    }
}