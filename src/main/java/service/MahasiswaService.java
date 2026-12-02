package service;

import dao.MahasiswaDAO;
import model.ModelMahasiswa2;
import java.util.List;

public class MahasiswaService {

    private MahasiswaDAO mahasiswaDAO;

    // Constructor kosong wajib ada untuk Spring
    public MahasiswaService() {
    }

    // Setter untuk Dependency Injection via Spring
    public void setMahasiswaDAO(MahasiswaDAO mahasiswaDAO) {
        this.mahasiswaDAO = mahasiswaDAO;
    }

    public void simpan(ModelMahasiswa2 mahasiswa) {
        mahasiswaDAO.simpan(mahasiswa);
    }

    public List<ModelMahasiswa2> getAll() {
        return mahasiswaDAO.getAll();
    }

    public void update(ModelMahasiswa2 mahasiswa) {
        mahasiswaDAO.update(mahasiswa);
    }

    public void hapus(int id) {
        mahasiswaDAO.hapus(id);
    }
}