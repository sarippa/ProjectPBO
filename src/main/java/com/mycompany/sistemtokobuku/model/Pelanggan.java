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
public class Pelanggan implements Serializable {
    private static final long serialVersionUID = 1L;

    private String kodePelanggan;
    private String nama;
    private String kota;

    public Pelanggan(String kodePelanggan, String nama, String kota) {
        this.kodePelanggan = kodePelanggan;
        this.nama = nama;
        this.kota = kota;
    }

    public String getKodePelanggan() { return kodePelanggan; }
    public String getNama() { return nama; }
    public String getKota() { return kota; }

    @Override
    public String toString() {
        return nama + " (" + kodePelanggan + " - " + kota + ")";
    }
}