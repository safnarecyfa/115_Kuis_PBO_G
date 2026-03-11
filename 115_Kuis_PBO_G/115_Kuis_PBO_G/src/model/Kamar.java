/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public abstract class Kamar {
    private String kodeReservasi;
    private ProfilTamu profilTamu;
    private int lamaMenginap;
    
    public Kamar(String kodeReservasi, ProfilTamu profilTamu, int lamaMenginap) throws DataInvalidException {
        if (lamaMenginap <= 0) {
            throw new DataInvalidException("Lama Menginap tidak valid!");
        }
        if (!kodeReservasi.startsWith("HTL")) {
            throw new DataInvalidException("Kode Reservasi harus diawali dengan HTL");
        }
        this.kodeReservasi = kodeReservasi;
        this.profilTamu = profilTamu;
        this.lamaMenginap = lamaMenginap;
    }
    public String getKodeReservasi(){
        return kodeReservasi;
    }
    public ProfilTamu getProfilTamu(){
        return profilTamu;
    }
    public int getLamaMenginap(){
        return lamaMenginap;
    }
    public abstract double hitungHarga();
}
