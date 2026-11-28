package application;

import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class SampleController {
	
	@FXML
	private TableView<Mahasiswa> tblMhs;
	
	@FXML
	private TableColumn<Mahasiswa, String> colNim;
	
	@FXML
	private TableColumn<Mahasiswa, String> colNama;
	
	private ObservableList<Mahasiswa> list;
	
	public void initialize() {
		colNim.setCellValueFactory(new PropertyValueFactory<>("nim"));
		colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
		
		List<Mahasiswa> listMhs = List.of(
				new Mahasiswa(1, "Joko", "123"),
				new Mahasiswa(2, "Prabs", "234"),
				new Mahasiswa(3, "Netanyahu", "345"),
				new Mahasiswa(4, "Bunted", "456"),
				new Mahasiswa(5, "Joe", "567"),
				new Mahasiswa(6, "Mama", "678"),
				new Mahasiswa(7, "Json", "789"),
				new Mahasiswa(8, "Jparent", "890"),
				new Mahasiswa(9, "Jarvis", "012"),
				new Mahasiswa(10, "Joko", "0012")
				);
		list = FXCollections.observableArrayList (listMhs);
		tblMhs.setItems(list);
	}
}