package modul;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormLaundry extends JFrame {
    JLabel lblId = new JLabel("ID Transaksi");
    JLabel lblNama = new JLabel("Nama Pelanggan");
    JLabel lblHP = new JLabel("No HP");
    JLabel lblJenis = new JLabel("Jenis Laundry");
    JLabel lblBerat = new JLabel("Berat (Kg)");
    JLabel lblHarga = new JLabel("Harga / Kg");
    JLabel lblTotal = new JLabel("Total");

    JTextField txtId = new JTextField();
    JTextField txtNama = new JTextField();
    JTextField txtHP = new JTextField();
    JTextField txtJenis = new JTextField();
    JTextField txtBerat = new JTextField();
    JTextField txtHarga = new JTextField();
    JTextField txtTotal = new JTextField();

    JButton btnSimpan = new JButton("Simpan");
    JButton btnCari = new JButton("Cari");
    JButton btnUbah = new JButton("Ubah");
    JButton btnHapus = new JButton("Hapus");
    JButton btnBersih = new JButton("Bersih");
    JButton btnLihat = new JButton("Lihat Data");
    JButton btnKeluar = new JButton("Keluar");

    LaundryDAO dao = new LaundryDAO();

    public FormLaundry() {
        setTitle("APLIKASI LAUNDRY");
        setSize(500, 450);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblId.setBounds(30, 20, 100, 25);    txtId.setBounds(150, 20, 120, 25);
        lblNama.setBounds(30, 60, 100, 25);  txtNama.setBounds(150, 60, 250, 25);
        lblHP.setBounds(30, 100, 100, 25);   txtHP.setBounds(150, 100, 180, 25);
        lblJenis.setBounds(30, 140, 100, 25); txtJenis.setBounds(150, 140, 180, 25);
        lblBerat.setBounds(30, 180, 100, 25); txtBerat.setBounds(150, 180, 120, 25);
        lblHarga.setBounds(30, 220, 100, 25); txtHarga.setBounds(150, 220, 120, 25);
        lblTotal.setBounds(30, 260, 100, 25); txtTotal.setBounds(150, 260, 150, 25);

        btnSimpan.setBounds(30, 320, 90, 30);
        btnCari.setBounds(130, 320, 90, 30);
        btnUbah.setBounds(230, 320, 90, 30);
        btnHapus.setBounds(330, 320, 90, 30);
        btnBersih.setBounds(30, 360, 90, 30);
        btnLihat.setBounds(130, 360, 120, 30);
        btnKeluar.setBounds(270, 360, 120, 30);

        add(lblId);     add(txtId);
        add(lblNama);   add(txtNama);
        add(lblHP);     add(txtHP);
        add(lblJenis);  add(txtJenis);
        add(lblBerat);  add(txtBerat);
        add(lblHarga);  add(txtHarga);
        add(lblTotal);  add(txtTotal);

        add(btnSimpan); add(btnCari);
        add(btnUbah);   add(btnHapus);
        add(btnBersih); add(btnLihat);
        add(btnKeluar);

        txtTotal.setEditable(false);

        btnSimpan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                simpan();
            }
        });

        btnCari.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cari();
            }
        });

        btnUbah.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ubah();
            }
        });

        btnHapus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hapus();
            }
        });

        btnBersih.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bersih();
            }
        });

        btnLihat.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                LihatLaundry lihat = new LihatLaundry();
                lihat.setVisible(true);
            }
        });

        btnKeluar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void simpan() {
        try {
            Laundry laundry = new Laundry();
            laundry.setNamaPelanggan(txtNama.getText());
            laundry.setNoHP(txtHP.getText());
            laundry.setJenisLaundry(txtJenis.getText());
            laundry.setBerat(Double.parseDouble(txtBerat.getText()));
            laundry.setHargaPerKg(Double.parseDouble(txtHarga.getText()));
            txtTotal.setText(String.valueOf(laundry.hitungTotal()));
            dao.simpan(laundry);
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan.");
            bersih();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Input tidak valid.");
        }
    }

    private void cari() {
        try {
            int id = Integer.parseInt(txtId.getText());
            Laundry laundry = dao.cari(id);
            if (laundry != null) {
                txtNama.setText(laundry.getNamaPelanggan());
                txtHP.setText(laundry.getNoHP());
                txtJenis.setText(laundry.getJenisLaundry());
                txtBerat.setText(String.valueOf(laundry.getBerat()));
                txtHarga.setText(String.valueOf(laundry.getHargaPerKg()));
                txtTotal.setText(String.valueOf(laundry.hitungTotal()));
            } else {
                JOptionPane.showMessageDialog(this, "Data tidak ditemukan.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Masukkan ID Transaksi.");
        }
    }

    private void ubah() {
        try {
            Laundry laundry = new Laundry();
            laundry.setIdTransaksi(Integer.parseInt(txtId.getText()));
            laundry.setNamaPelanggan(txtNama.getText());
            laundry.setNoHP(txtHP.getText());
            laundry.setJenisLaundry(txtJenis.getText());
            laundry.setBerat(Double.parseDouble(txtBerat.getText()));
            laundry.setHargaPerKg(Double.parseDouble(txtHarga.getText()));
            txtTotal.setText(String.valueOf(laundry.hitungTotal()));
            dao.ubah(laundry);
            JOptionPane.showMessageDialog(this, "Data berhasil diubah.");
            bersih();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Data gagal diubah.");
        }
    }

    private void hapus() {
        try {
            int id = Integer.parseInt(txtId.getText());
            int jawab = JOptionPane.showConfirmDialog(
                    this, "Yakin akan menghapus data?", "Konfirmasi",
                    JOptionPane.YES_NO_OPTION);
            if (jawab == JOptionPane.YES_OPTION) {
                dao.hapus(id);
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
                bersih();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Masukkan ID Transaksi.");
        }
    }

    private void bersih() {
        txtId.setText("");
        txtNama.setText("");
        txtHP.setText("");
        txtJenis.setText("");
        txtBerat.setText("");
        txtHarga.setText("");
        txtTotal.setText("");
        txtNama.requestFocus();
    }
}
