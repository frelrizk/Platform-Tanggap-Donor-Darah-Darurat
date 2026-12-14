package com.mycompany.donordarahdarurat;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {
    private SistemDonor sistem = new SistemDonor();
    private TextArea areaOutput = new TextArea();

    @Override
    public void start(Stage primaryStage) {
        // Memuat data tersimpan dari file serialization jika ada (Pertemuan 11)
        sistem.muatDataSerial("data_pendonor.ser");

        Label lblJudul = new Label("Platform Tanggap Donor Darah Darurat");
        lblJudul.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        // Form Input Pendonor menggunakan GridPane (Pertemuan 12)
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        TextField tfNama = new TextField();
        tfNama.setPromptText("Nama Pendonor");

        TextField tfDomisili = new TextField();
        tfDomisili.setPromptText("Kota / Domisili");

        ComboBox<String> cbGolongan = new ComboBox<>();
        cbGolongan.getItems().addAll("A", "B", "AB", "O");
        cbGolongan.setValue("O");

        ComboBox<String> cbRhesus = new ComboBox<>();
        cbRhesus.getItems().addAll("Positif", "Negatif");
        cbRhesus.setValue("Positif");

        Button btnTambah = new Button("Daftarkan Pendonor");
        Button btnCocokkan = new Button("Simulasi Permintaan Darurat (Gol O)");

        grid.add(new Label("Nama:"), 0, 0);
        grid.add(tfNama, 1, 0);
        grid.add(new Label("Domisili:"), 0, 1);
        grid.add(tfDomisili, 1, 1);
        grid.add(new Label("Gol. Darah:"), 0, 2);
        grid.add(cbGolongan, 1, 2);
        grid.add(new Label("Rhesus:"), 0, 3);
        grid.add(cbRhesus, 1, 3);
        grid.add(btnTambah, 0, 4);
        grid.add(btnCocokkan, 1, 4);

        areaOutput.setEditable(false);
        areaOutput.setPrefHeight(220);
        perbaruiTampilanDaftar();

        // Event Handling: Tambah Pendonor (Collection + Serialization + JDBC)
        btnTambah.setOnAction(e -> {
            if (!tfNama.getText().isEmpty() && !tfDomisili.getText().isEmpty()) {
                String id = "P-" + (sistem.getDaftarPendonor().size() + 1);
                Pendonor p = new Pendonor(
                    id,
                    tfNama.getText(),
                    tfDomisili.getText(),
                    cbGolongan.getValue(),
                    cbRhesus.getValue()
                );

                // Polymorphism demo di konsol
                p.tampilkanProfil();

                sistem.tambahPendonor(p);
                sistem.simpanDataSerial("data_pendonor.ser"); // Pertemuan 11
                DatabaseHelper.simpanKeDatabase(p);           // Pertemuan 13-14

                tfNama.clear();
                tfDomisili.clear();
                perbaruiTampilanDaftar();
            } else {
                areaOutput.appendText("\n[!] Nama dan Domisili wajib diisi.\n");
            }
        });

        // Event Handling: Pencocokan Pasien & Pendonor (Exception Handling + File Log)
        btnCocokkan.setOnAction(e -> {
            if (sistem.getDaftarPendonor().isEmpty()) {
                areaOutput.appendText("\n[!] Belum ada pendonor terdaftar.\n");
                return;
            }

            Pasien pasienDarurat = new Pasien("PS-01", "Rudi Hartono", "Bandar Lampung", "O", "RSUD Abdul Moeloek");
            pasienDarurat.tampilkanProfil();

            Pendonor targetPendonor = sistem.getDaftarPendonor().get(0);

            try {
                String hasil = sistem.prosesPencocokan(pasienDarurat, targetPendonor);
                sistem.simpanDataSerial("data_pendonor.ser");
                perbaruiTampilanDaftar();
                areaOutput.appendText("\n[SUKSES] " + hasil + "\n");
            } catch (GolonganTidakCocokException ex) {
                areaOutput.appendText("\n[ERROR] " + ex.getMessage() + "\n");
            }
        });

        VBox root = new VBox(15, lblJudul, grid, new Label("Daftar Pendonor & Log Aktivitas:"), areaOutput);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 540, 500);
        primaryStage.setTitle("Aplikasi Donor Darah Darurat - PBO");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void perbaruiTampilanDaftar() {
        StringBuilder sb = new StringBuilder("=== Daftar Pendonor Terdaftar ===\n");
        for (Pendonor p : sistem.getDaftarPendonor()) {
            sb.append(p.getIdPengguna()).append(" | ")
              .append(p.getNama()).append(" | Gol: ")
              .append(p.getGolonganDarah()).append(" (").append(p.getRhesus()).append(") | ")
              .append(p.getDomisili()).append(" | Status: ")
              .append(p.isTersedia() ? "Siap" : "Terjadwal").append("\n");
        }
        areaOutput.setText(sb.toString());
    }

    public static void main(String[] args) {
        launch(args);
    }
}