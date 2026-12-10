/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.sistemtokobuku.model;

/**
 *
 * @author user
 */
public interface ItemToko {
    String getId();
    String getJudul();
    double getHarga();
    int getQty();
    double hitungSubtotal(); // Polymorphic calculation per item type
    String formatRingkasan();
}