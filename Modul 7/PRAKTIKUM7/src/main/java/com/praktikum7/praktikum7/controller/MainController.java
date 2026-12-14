package com.praktikum7.praktikum7.controller;

import com.praktikum7.praktikum7.model.Buku;
import com.praktikum7.praktikum7.model.Pelanggan;
import com.praktikum7.praktikum7.model.Penjualan;
import com.praktikum7.praktikum7.util.DatabaseConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.*;
import java.time.LocalDate;

public class MainController {

    // --- KOMPONEN PELANGGAN ---
    @FXML private TextField tfNama, tfEmail, tfTelepon;
    @FXML private TableView<Pelanggan> tablePelanggan;
    @FXML private TableColumn<Pelanggan, String> colNama, colEmail, colTelepon;
    private ObservableList<Pelanggan> listPelanggan = FXCollections.observableArrayList();

    // --- KOMPONEN BUKU ---
    @FXML private TextField tfJudul, tfPenulis, tfHarga, tfStok;
    @FXML private TableView<Buku> tableBuku;
    @FXML private TableColumn<Buku, String> colJudul, colPenulis;
    @FXML private TableColumn<Buku, Double> colHarga;
    @FXML private TableColumn<Buku, Integer> colStok;
    private ObservableList<Buku> listBuku = FXCollections.observableArrayList();

    // --- KOMPONEN PENJUALAN ---
    @FXML private ComboBox<Pelanggan> cbPelanggan;
    @FXML private ComboBox<Buku> cbBuku;
    @FXML private TextField tfJumlah;
    @FXML private DatePicker dpTanggal;
    @FXML private TableView<Penjualan> tablePenjualan;
    @FXML private TableColumn<Penjualan, String> colPenjPelanggan, colPenjBuku;
    @FXML private TableColumn<Penjualan, Integer> colPenjJumlah;
    @FXML private TableColumn<Penjualan, Double> colPenjTotal;
    @FXML private TableColumn<Penjualan, Date> colPenjTanggal;
    private ObservableList<Penjualan> listPenjualan = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        setupTableColumns();
        loadPelanggan();
        loadBuku();
        loadPenjualan();

        // Listener saat baris tabel diklik untuk mengisi form otomatis
        tablePelanggan.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                tfNama.setText(newVal.getNama());
                tfEmail.setText(newVal.getEmail());
                tfTelepon.setText(newVal.getTelepon());
            }
        });

        tableBuku.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                tfJudul.setText(newVal.getJudul());
                tfPenulis.setText(newVal.getPenulis());
                tfHarga.setText(String.valueOf(newVal.getHarga()));
                tfStok.setText(String.valueOf(newVal.getStok()));
            }
        });

        tablePenjualan.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                tfJumlah.setText(String.valueOf(newVal.getJumlah()));
                dpTanggal.setValue(newVal.getTanggal().toLocalDate());
                cbPelanggan.getItems().stream()
                        .filter(p -> p.getPelangganId() == newVal.getPelangganId())
                        .findFirst().ifPresent(cbPelanggan::setValue);
                cbBuku.getItems().stream()
                        .filter(b -> b.getBukuId() == newVal.getBukuId())
                        .findFirst().ifPresent(cbBuku::setValue);
            }
        });
    }

    private void setupTableColumns() {
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colTelepon.setCellValueFactory(new PropertyValueFactory<>("telepon"));

        colJudul.setCellValueFactory(new PropertyValueFactory<>("judul"));
        colPenulis.setCellValueFactory(new PropertyValueFactory<>("penulis"));
        colHarga.setCellValueFactory(new PropertyValueFactory<>("harga"));
        colStok.setCellValueFactory(new PropertyValueFactory<>("stok"));

        colPenjPelanggan.setCellValueFactory(new PropertyValueFactory<>("namaPelanggan"));
        colPenjBuku.setCellValueFactory(new PropertyValueFactory<>("judulBuku"));
        colPenjJumlah.setCellValueFactory(new PropertyValueFactory<>("jumlah"));
        colPenjTotal.setCellValueFactory(new PropertyValueFactory<>("totalHarga"));
        colPenjTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggal"));
    }

    // ==================== CRUD PELANGGAN ====================
    private void loadPelanggan() {
        listPelanggan.clear();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Pelanggan")) {
            while (rs.next()) {
                listPelanggan.add(new Pelanggan(
                        rs.getInt("pelanggan_id"),
                        rs.getString("nama"),
                        rs.getString("email"),
                        rs.getString("telepon")
                ));
            }
            tablePelanggan.setItems(listPelanggan);
            cbPelanggan.setItems(listPelanggan);
        } catch (SQLException e) {
            showAlert("Error Load Pelanggan", e.getMessage());
        }
    }

    @FXML
    private void addPelanggan() {
        String sql = "INSERT INTO Pelanggan (nama, email, telepon) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tfNama.getText());
            ps.setString(2, tfEmail.getText());
            ps.setString(3, tfTelepon.getText());
            ps.executeUpdate();
            clearPelanggan();
            loadPelanggan();
        } catch (SQLException e) {
            showAlert("Error Add Pelanggan", e.getMessage());
        }
    }

    @FXML
    private void editPelanggan() {
        Pelanggan selected = tablePelanggan.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        String sql = "UPDATE Pelanggan SET nama=?, email=?, telepon=? WHERE pelanggan_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tfNama.getText());
            ps.setString(2, tfEmail.getText());
            ps.setString(3, tfTelepon.getText());
            ps.setInt(4, selected.getPelangganId());
            ps.executeUpdate();
            clearPelanggan();
            loadPelanggan();
            loadPenjualan();
        } catch (SQLException e) {
            showAlert("Error Edit Pelanggan", e.getMessage());
        }
    }

    @FXML
    private void deletePelanggan() {
        Pelanggan selected = tablePelanggan.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        String sql = "DELETE FROM Pelanggan WHERE pelanggan_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, selected.getPelangganId());
            ps.executeUpdate();
            clearPelanggan();
            loadPelanggan();
            loadPenjualan();
        } catch (SQLException e) {
            showAlert("Error Delete Pelanggan", e.getMessage());
        }
    }

    private void clearPelanggan() {
        tfNama.clear(); tfEmail.clear(); tfTelepon.clear();
    }

    // ==================== CRUD BUKU ====================
    private void loadBuku() {
        listBuku.clear();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Buku")) {
            while (rs.next()) {
                listBuku.add(new Buku(
                        rs.getInt("buku_id"),
                        rs.getString("judul"),
                        rs.getString("penulis"),
                        rs.getDouble("harga"),
                        rs.getInt("stok")
                ));
            }
            tableBuku.setItems(listBuku);
            cbBuku.setItems(listBuku);
        } catch (SQLException e) {
            showAlert("Error Load Buku", e.getMessage());
        }
    }

    @FXML
    private void addBuku() {
        String sql = "INSERT INTO Buku (judul, penulis, harga, stok) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tfJudul.getText());
            ps.setString(2, tfPenulis.getText());
            ps.setDouble(3, Double.parseDouble(tfHarga.getText()));
            ps.setInt(4, Integer.parseInt(tfStok.getText()));
            ps.executeUpdate();
            clearBuku();
            loadBuku();
        } catch (Exception e) {
            showAlert("Error Add Buku", e.getMessage());
        }
    }

    @FXML
    private void editBuku() {
        Buku selected = tableBuku.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        String sql = "UPDATE Buku SET judul=?, penulis=?, harga=?, stok=? WHERE buku_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tfJudul.getText());
            ps.setString(2, tfPenulis.getText());
            ps.setDouble(3, Double.parseDouble(tfHarga.getText()));
            ps.setInt(4, Integer.parseInt(tfStok.getText()));
            ps.setInt(5, selected.getBukuId());
            ps.executeUpdate();
            clearBuku();
            loadBuku();
            loadPenjualan();
        } catch (Exception e) {
            showAlert("Error Edit Buku", e.getMessage());
        }
    }

    @FXML
    private void deleteBuku() {
        Buku selected = tableBuku.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        String sql = "DELETE FROM Buku WHERE buku_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, selected.getBukuId());
            ps.executeUpdate();
            clearBuku();
            loadBuku();
            loadPenjualan();
        } catch (SQLException e) {
            showAlert("Error Delete Buku", e.getMessage());
        }
    }

    private void clearBuku() {
        tfJudul.clear(); tfPenulis.clear(); tfHarga.clear(); tfStok.clear();
    }

    // ==================== CRUD PENJUALAN ====================
    private void loadPenjualan() {
        listPenjualan.clear();
        String sql = "SELECT pj.*, p.nama, b.judul FROM Penjualan pj " +
                "JOIN Pelanggan p ON pj.pelanggan_id = p.pelanggan_id " +
                "JOIN Buku b ON pj.buku_id = b.buku_id";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                listPenjualan.add(new Penjualan(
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
            tablePenjualan.setItems(listPenjualan);
        } catch (SQLException e) {
            showAlert("Error Load Penjualan", e.getMessage());
        }
    }

    @FXML
    private void addPenjualan() {
        Pelanggan p = cbPelanggan.getValue();
        Buku b = cbBuku.getValue();
        if (p == null || b == null || dpTanggal.getValue() == null) return;

        int jumlah = Integer.parseInt(tfJumlah.getText());
        double totalHarga = jumlah * b.getHarga(); // Hitung total harga otomatis

        String sql = "INSERT INTO Penjualan (jumlah, total_harga, tanggal, pelanggan_id, buku_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, jumlah);
            ps.setDouble(2, totalHarga);
            ps.setDate(3, Date.valueOf(dpTanggal.getValue()));
            ps.setInt(4, p.getPelangganId());
            ps.setInt(5, b.getBukuId());
            ps.executeUpdate();
            clearPenjualan();
            loadPenjualan();
        } catch (Exception e) {
            showAlert("Error Add Penjualan", e.getMessage());
        }
    }

    @FXML
    private void editPenjualan() {
        Penjualan selected = tablePenjualan.getSelectionModel().getSelectedItem();
        Pelanggan p = cbPelanggan.getValue();
        Buku b = cbBuku.getValue();
        if (selected == null || p == null || b == null || dpTanggal.getValue() == null) return;

        int jumlah = Integer.parseInt(tfJumlah.getText());
        double totalHarga = jumlah * b.getHarga();

        String sql = "UPDATE Penjualan SET jumlah=?, total_harga=?, tanggal=?, pelanggan_id=?, buku_id=? WHERE penjualan_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, jumlah);
            ps.setDouble(2, totalHarga);
            ps.setDate(3, Date.valueOf(dpTanggal.getValue()));
            ps.setInt(4, p.getPelangganId());
            ps.setInt(5, b.getBukuId());
            ps.setInt(6, selected.getPenjualanId());
            ps.executeUpdate();
            clearPenjualan();
            loadPenjualan();
        } catch (Exception e) {
            showAlert("Error Edit Penjualan", e.getMessage());
        }
    }

    @FXML
    private void deletePenjualan() {
        Penjualan selected = tablePenjualan.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        String sql = "DELETE FROM Penjualan WHERE penjualan_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, selected.getPenjualanId());
            ps.executeUpdate();
            clearPenjualan();
            loadPenjualan();
        } catch (SQLException e) {
            showAlert("Error Delete Penjualan", e.getMessage());
        }
    }

    private void clearPenjualan() {
        tfJumlah.clear();
        dpTanggal.setValue(null);
        cbPelanggan.setValue(null);
        cbBuku.setValue(null);
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}