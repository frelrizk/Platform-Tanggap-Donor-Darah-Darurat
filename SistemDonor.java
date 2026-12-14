package com.mycompany.donordarahdarurat;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

public class SistemDonor {
    // Collection Framework
    private ArrayList<Pendonor> daftarPendonor = new ArrayList<>();
    private HashMap<String, Integer> stokKantongDarah = new HashMap<>();

    public SistemDonor() {
        stokKantongDarah.put("A", 5);
        stokKantongDarah.put("B", 3);
        stokKantongDarah.put("AB", 2);
        stokKantongDarah.put("O", 4);
    }

    public void tambahPendonor(Pendonor p) {
        daftarPendonor.add(p);
    }

    public ArrayList<Pendonor> getDaftarPendonor() {
        return daftarPendonor;
    }

    public HashMap<String, Integer> getStokKantongDarah() {
        return stokKantongDarah;
    }

    // Relasi Objek & Custom Exception
    public String prosesPencocokan(Pasien pasien, Pendonor pendonor) throws GolonganTidakCocokException {
        if (!pasien.getGolonganDibutuhkan().equalsIgnoreCase(pendonor.getGolonganDarah())) {
            throw new GolonganTidakCocokException("Golongan darah tidak cocok! Pasien butuh " 
                + pasien.getGolonganDibutuhkan() + ", pendonor bergolongan " + pendonor.getGolonganDarah());
        }
        if (!pendonor.isTersedia()) {
            throw new GolonganTidakCocokException("Pendonor " + pendonor.getNama() + " sedang tidak tersedia.");
        }

        pendonor.setTersedia(false);
        pendonor.kirimPeringatan(pasien.getRumahSakit());
        String log = "Cocok: Pendonor " + pendonor.getNama() + " -> Pasien " + pasien.getNama() + " di " + pasien.getRumahSakit();
        simpanLogTeks(log);
        return log;
    }

    // File I/O (Menulis Log ke File Teks)
    public void simpanLogTeks(String catatan) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("riwayat_donor.txt", true))) {
            writer.write(catatan);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Gagal menulis log: " + e.getMessage());
        }
    }

    // Object Serialization
    public void simpanDataSerial(String namaFile) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(namaFile))) {
            oos.writeObject(daftarPendonor);
        } catch (IOException e) {
            System.out.println("Gagal serialize data: " + e.getMessage());
        }
    }

    // Object Deserialization
    @SuppressWarnings("unchecked")
    public void muatDataSerial(String namaFile) {
        File file = new File(namaFile);
        if (!file.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(namaFile))) {
            daftarPendonor = (ArrayList<Pendonor>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Gagal deserialize data: " + e.getMessage());
        }
    }
}