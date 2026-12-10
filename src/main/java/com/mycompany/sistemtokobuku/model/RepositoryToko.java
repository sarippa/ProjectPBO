/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemtokobuku.model;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/**
 *
 * @author user
 */
public class RepositoryToko {
    // ArrayList menjaga urutan data; HashMap mempercepat pencarian O(1) berdasarkan ID buku
    private ArrayList<Buku> daftarBuku = new ArrayList<>();
    private final Map<String, Buku> indeksBukuById = new HashMap<>();

    public RepositoryToko() {
        seedDataAwal();
    }

    private void seedDataAwal() {
        try {
            tambahBuku(new Buku("B001", "Clean Code", 145000, 5));
            tambahBuku(new Komik("K1213L", "Tokyo Ghoul", 85000, 10, 14, "Sui Ishida", "Shueisha"));
        } catch (DataBukuException e) {
            System.err.println("Gagal memuat data awal: " + e.getMessage());
        }
    }

    public void tambahBuku(Buku buku) throws DataBukuException {
        if (buku == null) {
            throw new DataBukuException("Data buku tidak boleh kosong.");
        }
        if (indeksBukuById.containsKey(buku.getId())) {
            throw new DataBukuException("ID buku '" + buku.getId() + "' sudah terdaftar.");
        }
        daftarBuku.add(buku);
        indeksBukuById.put(buku.getId(), buku);
    }

    public Buku cariBukuById(String id) {
        if (id == null) return null;
        return indeksBukuById.get(id.trim().toUpperCase());
    }

    public List<Buku> getSemuaBuku() {
        return Collections.unmodifiableList(daftarBuku);
    }

    // File I/O & Character Stream (BufferedWriter / BufferedReader) untuk ekspor & impor laporan teks
    public void eksporLaporanTeks(File file) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("=== LAPORAN KATALOG SISTEM TOKO BUKU ===");
            writer.newLine();
            for (ItemToko item : daftarBuku) {
                writer.write(item.formatRingkasan());
                writer.newLine();
            }
        }
    }

    public String bacaLaporanTeks(File file) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                sb.append(baris).append(System.lineSeparator());
            }
        }
        return sb.toString();
    }

    // Object Serialization & Deserialization (ObjectOutputStream / ObjectInputStream)
    public void serializeKeFile(File file) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(daftarBuku);
        }
    }

    @SuppressWarnings("unchecked")
    public void deserializeDariFile(File file) throws IOException, ClassNotFoundException, DataBukuException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Object loaded = ois.readObject();
            if (!(loaded instanceof ArrayList<?>)) {
                throw new DataBukuException("Format file serialisasi tidak valid.");
            }
            ArrayList<Buku> loadedList = new ArrayList<>();
            Map<String, Buku> loadedMap = new HashMap<>();
            for (Object obj : (ArrayList<?>) loaded) {
                if (obj instanceof Buku b) {
                    loadedList.add(b);
                    loadedMap.put(b.getId(), b);
                }
            }
            this.daftarBuku = loadedList;
            this.indeksBukuById.clear();
            this.indeksBukuById.putAll(loadedMap);
        }
    }
}