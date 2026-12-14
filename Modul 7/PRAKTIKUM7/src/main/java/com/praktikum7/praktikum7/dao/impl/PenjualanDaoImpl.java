package com.praktikum7.praktikum7.dao.impl;

import com.praktikum7.praktikum7.dao.PenjualanDao;
import com.praktikum7.praktikum7.model.Penjualan;
import com.praktikum7.praktikum7.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PenjualanDaoImpl implements PenjualanDao {

    @Override
    public List<Penjualan> findAll() throws SQLException {
        List<Penjualan> list = new ArrayList<>();
        String sql = "SELECT pj.*, p.nama, b.judul FROM Penjualan pj " +
                "JOIN Pelanggan p ON pj.pelanggan_id = p.pelanggan_id " +
                "JOIN Buku b ON pj.buku_id = b.buku_id";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Penjualan(
                        rs.getInt("penjualan_id"),
                        rs.getInt("jumlah"),
                        rs.getDouble("total_harga"),
                        rs.getDate("tanggal"),
                        rs.getInt("pelanggan_id"),
                        rs.getInt("buku_id"),
                        rs.getString("nama"),
                        rs.getString("judul")
                ));
            }
        }
        return list;
    }

    @Override
    public void insert(Penjualan pj) throws SQLException {
        String sql = "INSERT INTO Penjualan (jumlah, total_harga, tanggal, pelanggan_id, buku_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pj.getJumlah());
            ps.setDouble(2, pj.getTotalHarga());
            ps.setDate(3, pj.getTanggal());
            ps.setInt(4, pj.getPelangganId());
            ps.setInt(5, pj.getBukuId());
            ps.executeUpdate();
        }
    }

    @Override
    public void update(Penjualan pj) throws SQLException {
        String sql = "UPDATE Penjualan SET jumlah=?, total_harga=?, tanggal=?, pelanggan_id=?, buku_id=? WHERE penjualan_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pj.getJumlah());
            ps.setDouble(2, pj.getTotalHarga());
            ps.setDate(3, pj.getTanggal());
            ps.setInt(4, pj.getPelangganId());
            ps.setInt(5, pj.getBukuId());
            ps.setInt(6, pj.getPenjualanId());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM Penjualan WHERE penjualan_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}