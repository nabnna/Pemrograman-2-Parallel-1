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

        tableMahasiswa.getItems().add(new Mahasiswa(1, "James", "1241014"));
        tableMahasiswa.getItems().add(new Mahasiswa(2, "Jeno", "1230423"));
        tableMahasiswa.getItems().add(new Mahasiswa(3, "Martin", "1240320"));
        tableMahasiswa.getItems().add(new Mahasiswa(4, "Haechan", "1230606"));
        tableMahasiswa.getItems().add(new Mahasiswa(5, "Juhoon", "1240103"));
        tableMahasiswa.getItems().add(new Mahasiswa(6, "Renjun", "1230323"));
        tableMahasiswa.getItems().add(new Mahasiswa(7, "Sean", "1240113"));
        tableMahasiswa.getItems().add(new Mahasiswa(8, "Jaemin", "1230813"));
        tableMahasiswa.getItems().add(new Mahasiswa(9, "Keonho", "1240214"));
        tableMahasiswa.getItems().add(new Mahasiswa(10, "Chenle", "1231122"));
    }
}
