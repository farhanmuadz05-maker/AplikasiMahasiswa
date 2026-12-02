package dao;

import config.HibernateUtil;
import model.ModelMahasiswa2;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class MahasiswaDAO {

    public void simpan(ModelMahasiswa2 mahasiswa) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(mahasiswa);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public List<ModelMahasiswa2> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM ModelMahasiswa2", ModelMahasiswa2.class).list();
        }
    }

    // --- TAMBAHAN DI DOKUMENTASI P4 ---
    public void update(ModelMahasiswa2 mahasiswa) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(mahasiswa); // Mengubah baris data di DB berdasarkan ID
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void hapus(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            ModelMahasiswa2 mahasiswa = session.get(ModelMahasiswa2.class, id);
            if (mahasiswa != null) {
                session.remove(mahasiswa);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
}