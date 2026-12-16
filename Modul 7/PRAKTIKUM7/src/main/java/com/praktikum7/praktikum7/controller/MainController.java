package com.praktikum7.praktikum7.controller;

import com.praktikum7.praktikum7.model.Buku;
import com.praktikum7.praktikum7.model.Pelanggan;
import com.praktikum7.praktikum7.model.Penjualan;
import com.praktikum7.praktikum7.service.BukuService;
import com.praktikum7.praktikum7.service.PelangganService;
import com.praktikum7.praktikum7.service.PenjualanService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.Date;
import java.sql.SQLException;

public class MainController {

    private final PelangganService pelangganService = new PelangganService();
    private final BukuService bukuService = new BukuService();
    private final PenjualanService penjualanService = new PenjualanService();

    @FXML private TextField tfNama, tfEmail, tfTelepon;
    @FXML private TableView<Pelanggan> tablePelanggan;
    @FXML private TableColumn<Pelanggan, String> colNama, colEmail, colTelepon;
    private final ObservableList<Pelanggan> listPelanggan = FXCollections.observableArrayList();

    @FXML private TextField tfJudul, tfPenulis, tfHarga, tfStok;
    @FXML private TableView<Buku> tableBuku;
    @FXML private TableColumn<Buku, String> colJudul, colPenulis;
    @FXML private TableColumn<Buku, Double> colHarga;
    @FXML private TableColumn<Buku, Integer> colStok;
    private final ObservableList<Buku> listBuku = FXCollections.observableArrayList();

    @FXML private ComboBox<Pelanggan> cbPelanggan;
    @FXML private ComboBox<Buku> cbBuku;
    @FXML private TextField tfJumlah;
    @FXML private DatePicker dpTanggal;
    @FXML private TableView<Penjualan> tablePenjualan;
    @FXML private TableColumn<Penjualan, String> colPenjPelanggan, colPenjBuku;
    @FXML private TableColumn<Penjualan, Integer> colPenjJumlah;
    @FXML private TableColumn<Penjualan, Double> colPenjTotal;
    @FXML private TableColumn<Penjualan, Date> colPenjTanggal;
    private final ObservableList<Penjualan> listPenjualan = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        setupTableColumns();
        loadPelanggan();
        loadBuku();
        loadPenjualan();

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

    private void loadPelanggan() {
        try {
            listPelanggan.setAll(pelangganService.getAllPelanggan());
            tablePelanggan.setItems(listPelanggan);
            cbPelanggan.setItems(listPelanggan);
        } catch (SQLException e) {
            showAlert("Error Load Pelanggan", e.getMessage());
        }
    }

    @FXML
    private void addPelanggan() {
        try {
            Pelanggan p = new Pelanggan(0, tfNama.getText(), tfEmail.getText(), tfTelepon.getText());
            pelangganService.addPelanggan(p);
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
        try {
            selected.setNama(tfNama.getText());
            selected.setEmail(tfEmail.getText());
            selected.setTelepon(tfTelepon.getText());
            pelangganService.updatePelanggan(selected);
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
        try {
            pelangganService.deletePelanggan(selected.getPelangganId());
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

    private void loadBuku() {
        try {
            listBuku.setAll(bukuService.getAllBuku());
            tableBuku.setItems(listBuku);
            cbBuku.setItems(listBuku);
        } catch (SQLException e) {
            showAlert("Error Load Buku", e.getMessage());
        }
    }

    @FXML
    private void addBuku() {
        try {
            Buku b = new Buku(0, tfJudul.getText(), tfPenulis.getText(),
                    Double.parseDouble(tfHarga.getText()), Integer.parseInt(tfStok.getText()));
            bukuService.addBuku(b);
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
        try {
            selected.setJudul(tfJudul.getText());
            selected.setPenulis(tfPenulis.getText());
            selected.setHarga(Double.parseDouble(tfHarga.getText()));
            selected.setStok(Integer.parseInt(tfStok.getText()));
            bukuService.updateBuku(selected);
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
        try {
            bukuService.deleteBuku(selected.getBukuId());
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

    private void loadPenjualan() {
        try {
            listPenjualan.setAll(penjualanService.getAllPenjualan());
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
        try {
            penjualanService.addPenjualan(p, b, Integer.parseInt(tfJumlah.getText()), dpTanggal.getValue());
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
        try {
            penjualanService.updatePenjualan(selected.getPenjualanId(), p, b,
                    Integer.parseInt(tfJumlah.getText()), dpTanggal.getValue());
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
        try {
            penjualanService.deletePenjualan(selected.getPenjualanId());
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
