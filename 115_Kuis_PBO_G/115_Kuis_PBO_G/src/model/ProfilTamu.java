/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public class ProfilTamu {
    private int NIK;
    private String nama;
    private int nomorTelp;
    
    public ProfilTamu(int NIK, String nama, int nomorTelp){
        this.NIK = NIK;
        this.nama = nama;
        this.nomorTelp = nomorTelp;
    }
    public String getProfilTamu(){
        return "   NIK            : " + NIK + "\n   Nama Lengkap   : " + nama + "\n   Nomor Telepon  : " + nomorTelp;
    }
}
