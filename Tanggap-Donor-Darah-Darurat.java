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
        System.out.println("=== Profil Pendonor Darah ===");
        System.out.println("Nama           : " + nama);
        System.out.println("Golongan Darah : " + golonganDarah + " (" + rhesus + ")");
        System.out.println("Status         : " + (isTersedia ? "Siap Donor" : "Belum Siap"));
        System.out.println("-----------------------------");
    }
}

public class DonorDarahApp {
    public static void main(String[] args) {
        Pendonor pendonor1 = new Pendonor("Siti Rahma", "O", "Positif");

        pendonor1.tampilkanProfil();
        pendonor1.tanggapiPermintaan("RSUD Kota");
        pendonor1.tampilkanProfil();
    }
}