package com.praktikum7.praktikum7.service;

import com.praktikum7.praktikum7.dao.BukuDao;
import com.praktikum7.praktikum7.dao.impl.BukuDaoImpl;
import com.praktikum7.praktikum7.model.Buku;

import java.sql.SQLException;
import java.util.List;

public class BukuService {
    private final BukuDao bukuDao = new BukuDaoImpl();

    public List<Buku> getAllBuku() throws SQLException {
        return bukuDao.findAll();
    }

    public void addBuku(Buku b) throws SQLException {
        bukuDao.insert(b);
    }

    public void updateBuku(Buku b) throws SQLException {
        bukuDao.update(b);
    }

    public void deleteBuku(int id) throws SQLException {
        bukuDao.delete(id);
    }
}