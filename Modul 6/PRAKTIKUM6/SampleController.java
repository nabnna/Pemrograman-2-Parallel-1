package application;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class SampleController {

    @FXML
    private TableView<Mahasiswa> tableMahasiswa;

    @FXML
    private TableColumn<Mahasiswa, String> colNim;

    @FXML
    private TableColumn<Mahasiswa, String> colNama;

    @FXML
    public void initialize() {
        colNim.setCellValueFactory(new PropertyValueFactory<>("nim"));
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));

        tableMahasiswa.getItems().add(new Mahasiswa(1, "John", "123"));
        tableMahasiswa.getItems().add(new Mahasiswa(2, "Jane", "123"));
        tableMahasiswa.getItems().add(new Mahasiswa(3, "Jono", "124123"));
        tableMahasiswa.getItems().add(new Mahasiswa(4, "Agus", "1241234"));
        tableMahasiswa.getItems().add(new Mahasiswa(5, "Budi", "1241235"));
        tableMahasiswa.getItems().add(new Mahasiswa(6, "Siti", "1241236"));
        tableMahasiswa.getItems().add(new Mahasiswa(7, "Andi", "1241237"));
        tableMahasiswa.getItems().add(new Mahasiswa(8, "Dewi", "1241238"));
        tableMahasiswa.getItems().add(new Mahasiswa(9, "Rizky", "1241239"));
        tableMahasiswa.getItems().add(new Mahasiswa(10, "Putri", "1241240"));
    }
}