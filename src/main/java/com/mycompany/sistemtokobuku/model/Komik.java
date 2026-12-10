/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemtokobuku.model;

/**
 *
 * @author user
 */
public class Komik extends Buku {
    private static final long serialVersionUID = 1L;

    private int volume;
    private String author;
    private String publisher;

    public Komik(String id, String judul, double harga, int qty,
                 int volume, String author, String publisher) throws DataBukuException {
        super(id, judul, harga, qty);
        setVolume(volume);
        setAuthor(author);
        setPublisher(publisher);
    }

    // Contoh polymorphism: komik volume kelipatan 5 mendapat diskon paket 5%
    @Override
    public double hitungSubtotal() {
        double subtotalNormal = super.hitungSubtotal();
        if (volume > 0 && volume % 5 == 0) {
            return subtotalNormal * 0.95;
        }
        return subtotalNormal;
    }

    @Override
    public String formatRingkasan() {
        return String.format("[KOMIK Vol.%d] %s | %s (%s) | Rp%,.0f | Qty: %d | Subtotal: Rp%,.0f",
                volume, id, judul, author, harga, qty, hitungSubtotal());
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) throws DataBukuException {
        if (volume <= 0) {
            throw new DataBukuException("Volume komik harus lebih dari 0.");
        }
        this.volume = volume;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) throws DataBukuException {
        if (author == null || author.trim().isEmpty()) {
            throw new DataBukuException("Nama author tidak boleh kosong.");
        }
        this.author = author.trim();
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) throws DataBukuException {
        if (publisher == null || publisher.trim().isEmpty()) {
            throw new DataBukuException("Nama publisher tidak boleh kosong.");
        }
        this.publisher = publisher.trim();
    }

    // Method alias menjaga kompatibilitas nama lama
    public int volume() { return getVolume(); }
    public String author() { return getAuthor(); }
    public String publisher() { return getPublisher(); }

    public void tampilkanDetailKomik() {
        System.out.println("Volume      : " + volume);
        System.out.println("Author      : " + author);
        System.out.println("Publisher   : " + publisher);
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        tampilkanDetailKomik();
    }
}