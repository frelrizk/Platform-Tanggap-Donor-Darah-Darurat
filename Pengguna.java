package com.mycompany.donordarahdarurat;

import java.io.Serializable;

public abstract class Pengguna implements Serializable {
    private static final long serialVersionUID = 1L;
    private String idPengguna;
    private String nama;
    private String domisili;

    public Pengguna(String idPengguna, String nama, String domisili) {
        this.idPengguna = idPengguna;
        this.nama = nama;
        this.domisili = domisili;
    }

    public String getIdPengguna() { return idPengguna; }
    public String getNama() { return nama; }
    public String getDomisili() { return domisili; }

    // Abstract method untuk Polymorphism (Pertemuan 7)
    public abstract void tampilkanProfil();
}