/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemtokobuku.model;
import java.io.Serializable;
/**
 *
 * @author user
 */
public class Buku implements ItemToko, Serializable {
    private static final long serialVersionUID = 1L;

    protected String id;
    protected String judul;
    protected double harga;
    protected int qty;

    public Buku(String id, String judul, double harga, int qty) throws DataBukuException {
        setId(id);
        setJudul(judul);
        setHarga(harga);
        setQty(qty);
    }

    @Override
    public double hitungSubtotal() {
        return this.harga * this.qty;
    }

    @Override
    public String formatRingkasan() {
        return String.format("[BUKU] %s | %s | Rp%,.0f | Qty: %d | Subtotal: Rp%,.0f",
                id, judul, harga, qty, hitungSubtotal());
    }

    public void tampilkanInfo() {
        System.out.println("ID Buku     : " + this.id);
        System.out.println("Judul Buku  : " + this.judul);
        System.out.println("Harga       : Rp" + String.format("%,.0f", this.harga));
        System.out.println("Qty         : " + this.qty);
        System.out.println("Total       : Rp" + String.format("%,.0f", hitungSubtotal()));
    }

    @Override
    public String getId() {
        return id;
    }

    public void setId(String id) throws DataBukuException {
        if (id == null || id.trim().isEmpty()) {
            throw new DataBukuException("ID buku tidak boleh kosong.");
        }
        this.id = id.trim().toUpperCase();
    }

    @Override
    public String getJudul() {
        return judul;
    }

    // Dipertahankan agar kompatibel dengan pemanggilan lama
    public String getjudul() {
        return judul;
    }

    public void setJudul(String judul) throws DataBukuException {
        if (judul == null || judul.trim().isEmpty()) {
            throw new DataBukuException("Judul buku tidak boleh kosong.");
        }
        this.judul = judul.trim();
    }

    @Override
    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) throws DataBukuException {
        if (harga < 0) {
            throw new DataBukuException("Harga tidak boleh negatif (input: " + harga + ").");
        }
        this.harga = harga;
    }

    @Override
    public int getQty() {
        return qty;
    }

    public void setQty(int qty) throws DataBukuException {
        if (qty < 0) {
            throw new DataBukuException("Stok/Qty tidak boleh negatif (input: " + qty + ").");
        }
        this.qty = qty;
    }
}