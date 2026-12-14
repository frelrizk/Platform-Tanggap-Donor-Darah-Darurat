package com.mycompany.donordarahdarurat;

public class Pasien extends Pengguna {
    private String golonganDibutuhkan;
    private String rumahSakit;

    public Pasien(String idPengguna, String nama, String domisili, String golonganDibutuhkan, String rumahSakit) {
        super(idPengguna, nama, domisili);
        this.golonganDibutuhkan = golonganDibutuhkan;
        this.rumahSakit = rumahSakit;
    }

    public String getGolonganDibutuhkan() { return golonganDibutuhkan; }
    public String getRumahSakit() { return rumahSakit; }

    @Override
    public void tampilkanProfil() {
        System.out.println("[Pasien] " + getNama() + " | Butuh Darah: " + golonganDibutuhkan + " | RS: " + rumahSakit);
    }
}