package com.praktikum7.praktikum7.service;

import com.praktikum7.praktikum7.dao.PenjualanDao;
import com.praktikum7.praktikum7.dao.impl.PenjualanDaoImpl;
import com.praktikum7.praktikum7.model.Buku;
import com.praktikum7.praktikum7.model.Pelanggan;
import com.praktikum7.praktikum7.model.Penjualan;

import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class PenjualanService {
    private final PenjualanDao penjualanDao = new PenjualanDaoImpl();

    public List<Penjualan> getAllPenjualan() throws SQLException {
        return penjualanDao.findAll();
    }

    public void addPenjualan(Pelanggan p, Buku b, int jumlah, LocalDate tanggal) throws SQLException {
        double totalHarga = jumlah * b.getHarga();
        Penjualan pj = new Penjualan(0, jumlah, totalHarga, Date.valueOf(tanggal),
                p.getPelangganId(), b.getBukuId(), p.getNama(), b.getJudul());
        penjualanDao.insert(pj);
    }

    public void updatePenjualan(int penjualanId, Pelanggan p, Buku b, int jumlah, LocalDate tanggal) throws SQLException {
        double totalHarga = jumlah * b.getHarga();
        Penjualan pj = new Penjualan(penjualanId, jumlah, totalHarga, Date.valueOf(tanggal),
                p.getPelangganId(), b.getBukuId(), p.getNama(), b.getJudul());
        penjualanDao.update(pj);
    }

    public void deletePenjualan(int id) throws SQLException {
        penjualanDao.delete(id);
    }
}