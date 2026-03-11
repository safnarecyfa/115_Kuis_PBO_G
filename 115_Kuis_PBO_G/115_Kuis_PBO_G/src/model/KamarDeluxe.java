/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public class KamarDeluxe extends Kamar implements LayananEksklusif{
    public KamarDeluxe(String kodeReservasi, ProfilTamu profilTamu, int lamaMenginap) throws DataInvalidException{
        super(kodeReservasi, profilTamu, lamaMenginap);
    }
    
    @Override
    public double hitungHarga(){
        return getLamaMenginap() * 700000;
    }
    
    @Override
    public String getFasilitasTambahan(){
        return "Sarapan Prasmanan";
    }
}
