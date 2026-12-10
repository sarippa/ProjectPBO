/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemtokobuku.controller;
import com.mycompany.sistemtokobuku.model.Buku;
import com.mycompany.sistemtokobuku.model.DataBukuException;
import com.mycompany.sistemtokobuku.model.ItemToko;
import com.mycompany.sistemtokobuku.model.Komik;
import com.mycompany.sistemtokobuku.model.Pelanggan;
import com.mycompany.sistemtokobuku.model.PesananToko;
import com.mycompany.sistemtokobuku.model.RepositoryToko;
import com.mycompany.sistemtokobuku.view.TokoBukuView;
import java.io.File;
import java.io.IOException;
import javafx.scene.control.Alert;
/**
 *
 * @author user
 */
public class TokoBukuController {
    private final RepositoryToko repository;
    private final TokoBukuView view;

    private static final File FILE_LAPORAN_TXT = new File("laporan_toko_buku.txt");
    private static final File FILE_SERIALIZED = new File("data_toko_buku.ser");

    public TokoBukuController(RepositoryToko repository, TokoBukuView view) {
        this.repository = repository;
        this.view = view;
        bindEvents();
        refreshDaftarBuku();
    }

    private void bindEvents() {
        view.getTipeBox().setOnAction(e -> {
            boolean isKomik = "Komik".equals(view.getTipeBox().getValue());
            view.setKomikFieldsDisabled(!isKomik);
        });

        view.getTambahBtn().setOnAction(e -> handleTambahItem());
        view.getCariBtn().setOnAction(e -> handleCariBuku());
        view.getBersihkanBtn().setOnAction(e -> {
            view.resetForm();
            view.setStatus("Form dibersihkan.");
        });
        view.getPesananDemoBtn().setOnAction(e -> handleSimulasiPesanan());

        view.getSimpanTxtBtn().setOnAction(e -> handleSimpanTxt());
        view.getBacaTxtBtn().setOnAction(e -> handleBacaTxt());
        view.getSerializeBtn().setOnAction(e -> handleSerialize());
        view.getDeserializeBtn().setOnAction(e -> handleDeserialize());
    }

    private void handleTambahItem() {
        boolean prosesSelesai = false;
        try {
            String tipe = view.getTipeBox().getValue();
            String id = view.getIdField().getText();
            String judul = view.getJudulField().getText();
            double harga = parseDoublePositif(view.getHargaField().getText(), "Harga");
            int qty = parseIntPositif(view.getQtyField().getText(), "Qty");

            Buku itemBaru;
            if ("Komik".equals(tipe)) {
                int volume = parseIntPositif(view.getVolumeField().getText(), "Volume");
                String author = view.getAuthorField().getText();
                String publisher = view.getPublisherField().getText();
                itemBaru = new Komik(id, judul, harga, qty, volume, author, publisher);
            } else {
                itemBaru = new Buku(id, judul, harga, qty);
            }

            repository.tambahBuku(itemBaru);
            refreshDaftarBuku();
            view.resetForm();
            view.setStatus("Berhasil menambahkan item: " + itemBaru.getId());
            prosesSelesai = true;
        } catch (NumberFormatException ex) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Input Angka Tidak Valid",
                    "Pastikan harga, qty, dan volume diisi dengan angka yang benar.");
        } catch (DataBukuException ex) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Validasi Gagal", ex.getMessage());
        } finally {
            if (!prosesSelesai) {
                view.setStatus("Penambahan item dibatalkan / perlu koreksi input.");
            }
        }
    }

    private void handleCariBuku() {
        String idCari = view.getCariIdField().getText();
        if (idCari == null || idCari.trim().isEmpty()) {
            view.tampilkanAlert(Alert.AlertType.WARNING, "Pencarian Kosong", "Masukkan ID buku terlebih dahulu.");
            return;
        }
        Buku ditemukan = repository.cariBukuById(idCari);
        if (ditemukan != null) {
            view.getOutputArea().setText("Hasil pencarian ID [" + idCari.trim().toUpperCase() + "]:\n"
                    + ditemukan.formatRingkasan());
            view.setStatus("Buku ditemukan: " + ditemukan.getJudul());
        } else {
            view.getOutputArea().setText("Buku dengan ID '" + idCari.trim().toUpperCase() + "' tidak ditemukan.");
            view.setStatus("ID tidak ditemukan di HashMap.");
        }
    }

    private void handleSimulasiPesanan() {
        try {
            Pelanggan pelanggan = new Pelanggan("PLG-01", "Shafira Muthia", "Bandar Lampung");
            PesananToko pesanan = new PesananToko("ORD-2026-001", pelanggan);
            for (Buku b : repository.getSemuaBuku()) {
                pesanan.tambahItem(b);
            }

            StringBuilder sb = new StringBuilder();
            sb.append("=== RINGKASAN PESANAN ===\n");
            sb.append("No. Pesanan : ").append(pesanan.getNomorPesanan()).append("\n");
            sb.append("Pelanggan   : ").append(pesanan.getPelanggan()).append("\n");
            for (ItemToko item : pesanan.getDaftarItem()) {
                sb.append("  - ").append(item.formatRingkasan()).append("\n");
            }
            sb.append(String.format("Total Bayar : Rp%,.0f\n", pesanan.hitungTotalPesanan()));
            view.getOutputArea().setText(sb.toString());
            view.setStatus("Simulasi pesanan dihitung dengan polymorphism.");
        } catch (DataBukuException ex) {
            view.tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan Pesanan", ex.getMessage());
        }
    }

    private void handleSimpanTxt() {
        try {
            repository.eksporLaporanTeks(FILE_LAPORAN_TXT);
            view.setStatus("Laporan TXT disimpan ke: " + FILE_LAPORAN_TXT.getAbsolutePath());
        } catch (IOException ex) {
            view.tampilkanAlert(Alert.AlertType.ERROR, "Gagal Menulis File", ex.getMessage());
        } finally {
            view.getSimpanTxtBtn().setDisable(false);
        }
    }

    private void handleBacaTxt() {
        try {
            if (!FILE_LAPORAN_TXT.exists()) {
                view.tampilkanAlert(Alert.AlertType.INFORMATION, "File Belum Ada",
                        "Simpan laporan TXT terlebih dahulu.");
                return;
            }
            String isi = repository.bacaLaporanTeks(FILE_LAPORAN_TXT);
            view.getOutputArea().setText(isi);
            view.setStatus("Berhasil membaca file TXT.");
        } catch (IOException ex) {
            view.tampilkanAlert(Alert.AlertType.ERROR, "Gagal Membaca File", ex.getMessage());
        }
    }

    private void handleSerialize() {
        try {
            repository.serializeKeFile(FILE_SERIALIZED);
            view.setStatus("Data berhasil di-serialize ke: " + FILE_SERIALIZED.getName());
        } catch (IOException ex) {
            view.tampilkanAlert(Alert.AlertType.ERROR, "Gagal Serialization", ex.getMessage());
        }
    }

    private void handleDeserialize() {
        try {
            if (!FILE_SERIALIZED.exists()) {
                view.tampilkanAlert(Alert.AlertType.INFORMATION, "File .ser Belum Ada",
                        "Lakukan Serialize terlebih dahulu.");
                return;
            }
            repository.deserializeDariFile(FILE_SERIALIZED);
            refreshDaftarBuku();
            view.setStatus("Data berhasil di-deserialize dari " + FILE_SERIALIZED.getName());
        } catch (IOException | ClassNotFoundException | DataBukuException ex) {
            view.tampilkanAlert(Alert.AlertType.ERROR, "Gagal Deserialization", ex.getMessage());
        }
    }

    private void refreshDaftarBuku() {
        StringBuilder sb = new StringBuilder("=== DAFTAR ITEM TOKO BUKU ===\n");
        for (ItemToko item : repository.getSemuaBuku()) {
            sb.append(item.formatRingkasan()).append("\n");
        }
        view.getOutputArea().setText(sb.toString());
    }

    private double parseDoublePositif(String raw, String namaField) throws DataBukuException {
        if (raw == null || raw.trim().isEmpty()) {
            throw new DataBukuException(namaField + " wajib diisi.");
        }
        double nilai = Double.parseDouble(raw.trim());
        if (nilai < 0) {
            throw new DataBukuException(namaField + " tidak boleh negatif.");
        }
        return nilai;
    }

    private int parseIntPositif(String raw, String namaField) throws DataBukuException {
        if (raw == null || raw.trim().isEmpty()) {
            throw new DataBukuException(namaField + " wajib diisi.");
        }
        int nilai = Integer.parseInt(raw.trim());
        if (nilai < 0) {
            throw new DataBukuException(namaField + " tidak boleh negatif.");
        }
        return nilai;
    }
}