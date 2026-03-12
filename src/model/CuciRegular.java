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
public class CuciRegular extends PaketCuci {

    public CuciRegular(double hargaDasar) throws DataPaketTidakValidException {
        super("Cuci Regular", hargaDasar);
    }

    @Override
    public double hitungTotalBiaya() {
        return hargaDasar;
    }
}
