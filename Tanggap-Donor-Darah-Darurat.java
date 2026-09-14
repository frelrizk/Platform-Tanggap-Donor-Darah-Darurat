class Pendonor {
    private String nama;
    private String golonganDarah;
    private String rhesus;
    private boolean isTersedia;

    public Pendonor(String nama, String golonganDarah, String rhesus) {
        this.nama = nama;
        this.golonganDarah = golonganDarah;
        this.rhesus = rhesus;
        this.isTersedia = true;
    }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getGolonganDarah() { return golonganDarah; }
    public void setGolonganDarah(String golonganDarah) { this.golonganDarah = golonganDarah; }

    public String getRhesus() { return rhesus; }
    public void setRhesus(String rhesus) { this.rhesus = rhesus; }

    public boolean isTersedia() { return isTersedia; }
    public void setTersedia(boolean tersedia) { this.isTersedia = tersedia; }

    public void tanggapiPermintaan(String rumahSakit) {
        if (isTersedia) {
            setTersedia(false);
            System.out.println(getNama() + " bersedia mendonor di " + rumahSakit);
        } else {
            System.out.println(getNama() + " sedang tidak tersedia untuk donor.");
        }
    }
}

public class DonorDarahApp {
    public static void main(String[] args) {
        Pendonor p = new Pendonor("Siti Rahma", "O", "Positif");
        System.out.println("Nama Pendonor: " + p.getNama());
        p.tanggapiPermintaan("RSUD Kota");
    }
}