package com.praktikum7.praktikum7.dao;

import com.praktikum7.praktikum7.model.Pelanggan;
import java.sql.SQLException;
import java.util.List;

public interface PelangganDao {
    List<Pelanggan> findAll() throws SQLException;
    void insert(Pelanggan pelanggan) throws SQLException;
    void update(Pelanggan pelanggan) throws SQLException;
    void delete(int id) throws SQLException;
}