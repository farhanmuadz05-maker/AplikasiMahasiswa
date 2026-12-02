
package controller;

import java.util.List;
import javax.swing.JOptionPane;
import model.ModelMahasiswa2;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import service.MahasiswaService;
import view.MahasiswaView2;

public class MahasiswaController2 {

    private MahasiswaView2 view;
    private MahasiswaService service;
    private List<ModelMahasiswa2> daftarMahasiswa;
    private int selectedId = -1;

    public MahasiswaController2(MahasiswaView2 view) {
        this.view = view;

        // Inisialisasi Spring IoC Container
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext2.xml");

        // Mengambil objek MahasiswaService dari Spring Container
        this.service = (MahasiswaService) context.getBean("mahasiswaService");

        initController();
        muatData();
    }

    private void initController() {
        view.btnSimpan.addActionListener(e -> simpanMahasiswa());
        view.btnUbah.addActionListener(e -> ubahMahasiswa());
        view.btnHapus.addActionListener(e -> hapusMahasiswa());

        view.tblMahasiswa.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = view.tblMahasiswa.getSelectedRow();
                if (selectedRow != -1 && selectedRow < daftarMahasiswa.size()) {
                    ModelMahasiswa2 mhs = daftarMahasiswa.get(selectedRow);
                    selectedId = mhs.getId();

                    view.txtNpm.setText(mhs.getNpm());
                    view.txtNama.setText(mhs.getNama());
                    view.txtKelas.setText(mhs.getKelas());
                }
            }
        });
    }

    private void muatData() {
        daftarMahasiswa = service.getAll();
        tampilkanData();
    }

    private void simpanMahasiswa() {
        String npm = view.txtNpm.getText().trim();
        String nama = view.txtNama.getText().trim();
        String kelas = view.txtKelas.getText().trim();

        if (npm.isEmpty() || nama.isEmpty() || kelas.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Semua data harus diisi!");
            return;
        }

        ModelMahasiswa2 mahasiswa = new ModelMahasiswa2(npm, nama, kelas);
        service.simpan(mahasiswa);

        muatData();
        bersihkanForm();
        JOptionPane.showMessageDialog(view, "Data berhasil disimpan via Spring Service!");
    }

    private void ubahMahasiswa() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(view, "Pilih baris pada tabel terlebih dahulu yang ingin diubah!");
            return;
        }

        String npm = view.txtNpm.getText().trim();
        String nama = view.txtNama.getText().trim();
        String kelas = view.txtKelas.getText().trim();

        if (npm.isEmpty() || nama.isEmpty() || kelas.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Semua data harus diisi!");
            return;
        }

        ModelMahasiswa2 mahasiswa = new ModelMahasiswa2(npm, nama, kelas);
        mahasiswa.setId(selectedId);

        service.update(mahasiswa);

        muatData();
        bersihkanForm();
        JOptionPane.showMessageDialog(view, "Data berhasil diperbarui via Spring Service!");
    }

    private void hapusMahasiswa() {
        int selectedRow = view.tblMahasiswa.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(view, "Pilih data di tabel yang ingin dihapus!");
            return;
        }

        ModelMahasiswa2 mhsDipilih = daftarMahasiswa.get(selectedRow);
        service.hapus(mhsDipilih.getId());

        muatData();
        bersihkanForm();
        JOptionPane.showMessageDialog(view, "Data berhasil dihapus via Spring Service!");
    }

    private void tampilkanData() {
        view.tableModel.setRowCount(0);
        for (ModelMahasiswa2 mhs : daftarMahasiswa) {
            view.tableModel.addRow(new Object[]{
                mhs.getNpm(),
                mhs.getNama(),
                mhs.getKelas()
            });
        }
    }

    private void bersihkanForm() {
        selectedId = -1;
        view.txtNpm.setText("");
        view.txtNama.setText("");
        view.txtKelas.setText("");
        view.tblMahasiswa.clearSelection();
    }
}
