package com.mycompany.donordarahdarurat;

public class Pendonor extends Pengguna implements NotifikasiDarurat {
    // Field khusus milik Pendonor (idPengguna, nama, dan domisili sudah diwarisi dari class Pengguna)
    private String golonganDarah;
    private String rhesus;
    private boolean isTersedia;

    // Constructor memanggil constructor superclass (Pengguna) menggunakan super()
    public Pendonor(String idPengguna, String nama, String domisili, String golonganDarah, String rhesus) {
        super(idPengguna, nama, domisili);
        this.golonganDarah = golonganDarah;
        this.rhesus = rhesus;
        this.isTersedia = true;
    }

    // Getter & Setter (Encapsulation)
    public String getGolonganDarah() {
        return golonganDarah;
    }

    public void setGolonganDarah(String golonganDarah) {
        this.golonganDarah = golonganDarah;
    }

    public String getRhesus() {
        return rhesus;
    }

    public void setRhesus(String rhesus) {
        this.rhesus = rhesus;
    }

    public boolean isTersedia() {
        return isTersedia;
    }

    public void setTersedia(boolean tersedia) {
        isTersedia = tersedia;
    }

    // Overriding method dari abstract class Pengguna (Polymorphism)
    @Override
    public void tampilkanProfil() {
        System.out.println("=== Profil Pendonor Darah ===");
        System.out.println("ID             : " + getIdPengguna());
        System.out.println("Nama           : " + getNama());
        System.out.println("Golongan Darah : " + golonganDarah + " (" + rhesus + ")");
        System.out.println("Domisili       : " + getDomisili());
        System.out.println("Status         : " + (isTersedia ? "Siap Donor" : "Sedang Tidak Tersedia"));
    }

    // Implementasi method dari interface NotifikasiDarurat (Abstraction)
    @Override
    public void kirimPeringatan(String lokasiRS) {
        System.out.println("ALERT DARURAT dikirim ke " + getNama() + " untuk donor di " + lokasiRS + ".");
    }
}