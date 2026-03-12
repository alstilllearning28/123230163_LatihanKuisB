/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import exception.*;
/**
 *
 * @author alama
 */
public abstract class PaketCuci {
    protected String namaPaket;
    protected double hargaDasar;

    public PaketCuci(String namaPaket, double hargaDasar) throws DataPaketTidakValidException {
        if (0 > hargaDasar) {
            throw new DataPaketTidakValidException("Harga dasar tidak boleh 0 atau negatif!");
        }
        this.namaPaket = namaPaket;
        this.hargaDasar = hargaDasar;
    }

    public String getNamaPaket() {
        return namaPaket;
    }

    public abstract double hitungTotalBiaya();
}
