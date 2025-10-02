package com.pertemuan3;

public class App {
    public static void main(String[] args) throws Exception {
        Mahasiswa Mahasiswa1 = new Mahasiswa("Agis", "Teknik Informatika", "4524210056", 3.9);
        Mahasiswa Mahasiswa2 = new Mahasiswa("Fadhil", "Teknik Industri", "4524210032", 3.8);
        Mahasiswa1.tampilData();
        Mahasiswa2.tampilData();

        pegawai pegawai1 = new pegawai("baim", "4524210141", "Prak.PBO");
        pegawai pegawai2 = new pegawai("Satrio", "4524210013", "Prak.Alpro");

        pegawai1.tampilData();
        pegawai2.tampilData(); 
        pegawai1.istirahat();
        pegawai2.istirahat();
        pegawai1.ajar();
        pegawai2.ajar();
        
    }

}