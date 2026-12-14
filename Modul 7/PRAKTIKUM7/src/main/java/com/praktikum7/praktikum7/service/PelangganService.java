package com.praktikum7.praktikum7.service;

import com.praktikum7.praktikum7.dao.PelangganDao;
import com.praktikum7.praktikum7.dao.impl.PelangganDaoImpl;
import com.praktikum7.praktikum7.model.Pelanggan;

import java.sql.SQLException;
import java.util.List;

public class PelangganService {
    private final PelangganDao pelangganDao = new PelangganDaoImpl();

    public List<Pelanggan> getAllPelanggan() throws SQLException {
        return pelangganDao.findAll();
    }

    public void addPelanggan(Pelanggan p) throws SQLException {
        pelangganDao.insert(p);
    }

    public void updatePelanggan(Pelanggan p) throws SQLException {
        pelangganDao.update(p);
    }

    public void deletePelanggan(int id) throws SQLException {
        pelangganDao.delete(id);
    }
}