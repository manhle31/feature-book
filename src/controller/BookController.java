package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Book;

public class BookController {

    @FXML private TextField txtId, txtTitle, txtAuthor, txtYear, txtPrice, txtSearch;
    @FXML private TableView<Book> tableBooks;
    @FXML private TableColumn<Book, String> colId, colTitle, colAuthor;
    @FXML private TableColumn<Book, Integer> colYear;
    @FXML private TableColumn<Book, Double> colPrice;

    private ObservableList<Book> bookList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getId()));
        colTitle.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTitle()));
        colAuthor.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getAuthor()));
        colYear.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getYear()).asObject());
        colPrice.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getPrice()).asObject());
        tableBooks.setItems(bookList);
    }

    @FXML
    private void addBook() {
        try {
            Book book = new Book(
                    txtId.getText(),
                    txtTitle.getText(),
                    txtAuthor.getText(),
                    Integer.parseInt(txtYear.getText()),
                    Double.parseDouble(txtPrice.getText())
            );
            bookList.add(book);
            clearFields();
        } catch (Exception e) {
            showAlert("Lỗi", "Vui lòng nhập đúng định dạng!");
        }
    }

    @FXML
    private void deleteBook() {
        Book selected = tableBooks.getSelectionModel().getSelectedItem();
        if (selected != null) {
            bookList.remove(selected);
        } else {
            showAlert("Thông báo", "Vui lòng chọn sách cần xóa!");
        }
    }

    @FXML
    private void searchBook() {
        String keyword = txtSearch.getText().toLowerCase();
        tableBooks.setItems(bookList.filtered(
                b -> b.getTitle().toLowerCase().contains(keyword) ||
                        b.getAuthor().toLowerCase().contains(keyword)
        ));
    }

    @FXML
    private void resetTable() {
        tableBooks.setItems(bookList);
    }

    private void clearFields() {
        txtId.clear(); txtTitle.clear(); txtAuthor.clear();
        txtYear.clear(); txtPrice.clear();
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
