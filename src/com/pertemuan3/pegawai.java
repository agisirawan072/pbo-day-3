package com.pertemuan3;
class pegawai {
    public String nama;
    public String npwp;
    public String matakuliahh;

    pegawai(String paramNama, String paramNpwp, String paramMatakuliahh) {
        nama = paramNama;
        npwp = paramNpwp;
        matakuliahh = paramMatakuliahh;
    }

    public void tampilData() {
        System.out.println("Nama         : " + nama);
        System.out.println("Npwp         : " + npwp);
        System.out.println("Mata Kuliah  : " + matakuliahh);
    }

    private void mengajar() {
        System.out.println("Dosen " + nama + " sedang mengajar" + matakuliahh);
    }

    protected void istirahat() {
        System.out.println("Dosen " + nama + " sedang istirahat");
    }
    public void ajar() {
        mengajar();
    }
    
}