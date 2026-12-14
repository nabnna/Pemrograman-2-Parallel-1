package com.praktikum7.praktikum7.dao;

import com.praktikum7.praktikum7.model.Penjualan;
import java.sql.SQLException;
import java.util.List;

public interface PenjualanDao {
    List<Penjualan> findAll() throws SQLException;
    void insert(Penjualan penjualan) throws SQLException;
    void update(Penjualan penjualan) throws SQLException;
    void delete(int id) throws SQLException;
}