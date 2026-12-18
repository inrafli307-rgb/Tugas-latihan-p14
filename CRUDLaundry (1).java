package modul;

import java.util.ArrayList;

public interface CRUDLaundry {
    // Menyimpan data laundry
    public void simpan(Laundry laundry);

    // Mengubah data laundry
    public void ubah(Laundry laundry);

    // Menghapus data laundry
    public void hapus(int idTransaksi);

    // Mencari data laundry berdasarkan ID
    public Laundry cari(int idTransaksi);

    // Menampilkan seluruh data laundry
    public ArrayList<Laundry> tampilSemua();
}
