package com.praktikum7.praktikum7.dao;

import com.praktikum7.praktikum7.model.Buku;
import java.sql.SQLException;
import java.util.List;

public interface BukuDao {
    List<Buku> findAll() throws SQLException;
    void insert(Buku buku) throws SQLException;
    void update(Buku buku) throws SQLException;
    void delete(int id) throws SQLException;
}