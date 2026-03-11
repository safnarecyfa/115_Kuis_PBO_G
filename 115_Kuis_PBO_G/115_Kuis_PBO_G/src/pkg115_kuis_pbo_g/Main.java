/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg115_kuis_pbo_g;

import java.util.Scanner;
import model.*;
/**
 *
 * @author Lab Informatika
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        Kamar[] tipeKamar = new Kamar[100];
        int jumlahKamar = 0;
        
        System.out.println("========== DATA RESERVASI ==========");
        
        boolean lanjut = true;
        
        while (lanjut) {            
            System.out.println("\n ----- Input Data Kamar ke-" + (jumlahKamar+1) + " -----");
            
            try {
                System.out.print("Kode Reservasi         : ");
                String kode = input.nextLine();
                
                System.out.print("NIK                    : ");
                int NIK = Integer.parseInt(input.nextLine());
                
                System.out.print("Nama Lengkap           : ");
                String nama = input.nextLine();
                
                System.out.print("Nomor Telepon          : ");
                int nomorTelp = Integer.parseInt(input.nextLine());
                
                System.out.print("Lama Menginap          : ");
                int hari = Integer.parseInt(input.nextLine());
              
                System.out.println("---- Jenis Kamar ----");
                System.out.println("1. Standar");
                System.out.println("2. Deluxe");
                System.out.println("3. Suite");
                System.out.print("Pilih jenis kamar (1/2/3) : ");
                int pilih = Integer.parseInt(input.nextLine());
                
                ProfilTamu profilTamu = new ProfilTamu(NIK, nama, nomorTelp);
                
                Kamar kamar = null;
                
                if (pilih == 1) {
                    kamar = new KamarStandar(kode, profilTamu, hari);
                } else if (pilih == 2) {
                    kamar = new KamarDeluxe(kode, profilTamu, hari);
                } else if (pilih == 3) {
                    kamar = new KamarSuite(kode, profilTamu, hari);
                } else {
                    System.out.println("Jenis Kamar tidak valid!");
                    continue;
                }
                
                tipeKamar[jumlahKamar] = kamar;
                jumlahKamar++;
                
                System.out.println("[INFO] Data Kamar berhasil masuk");
                
            } catch (DataInvalidException e) {
                System.out.println("[DITOLAK] " + e.getMessage());
            } catch (NumberFormatException e){
                System.out.println("[ERROR SYSTEM] Input NIK/Nomor Telepon/Lama Menginap harus berupa angka!");
            }
            
            System.out.print("\nMasukkan Data Kamar lain? (y/n): ");
            String jawab = input.nextLine();
            
            if (jawab.equalsIgnoreCase("n")) {
                lanjut = false;
            }
        }
        // Rekapitulasi Data
        System.out.println("===================================");
        System.out.println("         REKAPITULASI DATA         ");
        System.out.println("===================================");
        
        if (jumlahKamar == 0) {
            System.out.println("Belum ada data masuk!");
        } else {
            for (int i = 0; i < jumlahKamar; i++) {
                Kamar k = tipeKamar[i];
                
                System.out.println("Kode Reservasi : " + k.getKodeReservasi());
                System.out.println("Detail Tamu\n" + k.getProfilTamu().getProfilTamu());
                System.out.println("Total Tagihan  : Rp " + k.hitungHarga());
                
                if (k instanceof LayananEksklusif) {
                    LayananEksklusif eks = (LayananEksklusif) k;
                    System.out.println("Fasilitas      : " + eks.getFasilitasTambahan());
                }
                System.out.println("----------------------------------");
            }
        }
        System.out.println("Sesi reservasi diakhiri.");
    }
}
