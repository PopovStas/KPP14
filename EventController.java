package lab14;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;

public class EventController extends Application {
    private EventService service = new EventService(new MeetingDAOImpl());
    private TableView<Event> table = new TableView<>();
    private ObservableList<Event> data = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {
        // Поля введення
        TextField nameField = new TextField();
        TextField placeField = new TextField();
        DatePicker datePicker = new DatePicker();

        // Кнопки
        Button addBtn = new Button("Додати");
        Button updateBtn = new Button("Редагувати");
        Button deleteBtn = new Button("Видалити");

        // Колонки таблиці
        TableColumn<Event, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getId())));

        TableColumn<Event, String> nameCol = new TableColumn<>("Назва");
        nameCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getName()));

        TableColumn<Event, String> placeCol = new TableColumn<>("Місце");
        placeCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPlace()));

        TableColumn<Event, String> dateCol = new TableColumn<>("Дата");
        dateCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDate().toString()));

        table.getColumns().addAll(idCol, nameCol, placeCol, dateCol);
        table.setItems(data);

        // Логіка кнопок
        addBtn.setOnAction(e -> {
            Event ev = new Event(service.getEvents().size() + 1,
                    nameField.getText(),
                    placeField.getText(),
                    datePicker.getValue() != null ? datePicker.getValue() : LocalDate.now());
            service.addEvent(ev);
            refreshTable();
            clearForm(nameField, placeField, datePicker);
        });

        updateBtn.setOnAction(e -> {
            Event selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                selected.setName(nameField.getText());
                selected.setPlace(placeField.getText());
                selected.setDate(datePicker.getValue() != null ? datePicker.getValue() : LocalDate.now());
                service.updateEvent(selected);
                refreshTable();
                clearForm(nameField, placeField, datePicker);
            }
        });

        deleteBtn.setOnAction(e -> {
            Event selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                service.deleteEvent(selected);
                refreshTable();
                clearForm(nameField, placeField, datePicker);
            }
        });

        // Форма введення
        VBox form = new VBox(5,
                new Label("Назва:"), nameField,
                new Label("Місце:"), placeField,
                new Label("Дата:"), datePicker,
                new HBox(5, addBtn, updateBtn, deleteBtn));

        var root = new BorderPane();
        root.setCenter(table);
        root.setBottom(form);

        stage.setScene(new Scene(root, 600, 400));
        stage.setTitle("Система обліку подій");
        stage.show();

        refreshTable();
    }

    private void refreshTable() {
        data.setAll(service.getEvents());
    }

    private void clearForm(TextField nameField, TextField placeField, DatePicker datePicker) {
        nameField.clear();
        placeField.clear();
        datePicker.setValue(null);
    }
}
