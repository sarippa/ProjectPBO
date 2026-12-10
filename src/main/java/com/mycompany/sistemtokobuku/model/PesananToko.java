/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemtokobuku.model;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/**
 *
 * @author user
 */
public class PesananToko implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nomorPesanan;
    private Pelanggan pelanggan;
    private final List<ItemToko> daftarItem = new ArrayList<>();

    public PesananToko(String nomorPesanan, Pelanggan pelanggan) {
        this.nomorPesanan = nomorPesanan;
        this.pelanggan = pelanggan;
    }

    public void tambahItem(ItemToko item) throws DataBukuException {
        if (item == null) {
            throw new DataBukuException("Item pesanan tidak boleh null.");
        }
        daftarItem.add(item);
    }

    public double hitungTotalPesanan() {
        double total = 0;
        for (ItemToko item : daftarItem) {
            total += item.hitungSubtotal(); // Dynamic dispatch / polymorphism
        }
        return total;
    }

    public String getNomorPesanan() { return nomorPesanan; }
    public Pelanggan getPelanggan() { return pelanggan; }
    public List<ItemToko> getDaftarItem() { return Collections.unmodifiableList(daftarItem); }
}