import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import java.util.Calendar;
import java.util.GregorianCalendar;
import javafx.scene.control.Dialog;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;
import javafx.scene.control.ListView;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ButtonBar;

public class CalendarController {

    @FXML
    private ComboBox<String> monthComboBox;

    @FXML
    private TextField yearField;

    @FXML
    private GridPane calendarGrid;
    @FXML
    private CalendarData calendarData;

    @FXML
    public void initialize() {
        calendarData = new CalendarData();
        monthComboBox.getItems().addAll(
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
        );


        Calendar now = Calendar.getInstance();
        monthComboBox.getSelectionModel().select(now.get(Calendar.MONTH));
        yearField.setText(String.valueOf(now.get(Calendar.YEAR)));
        refreshCalendar(null);


    }

    // I decide to add this to show error messages like invalid year input
    public void showError(String message, String title)
    {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
    @FXML
    void refreshCalendar(ActionEvent event) {
        calendarGrid.getChildren().clear();
        int month = monthComboBox.getSelectionModel().getSelectedIndex();
        int year;
        try {
            year = Integer.parseInt(yearField.getText());
        } catch (NumberFormatException e) {
            showError("Invalid year input. Please enter a valid year.", "Input Error");
            return;
        }
        Calendar cal = new GregorianCalendar(year, month, 1);
        int daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
        int startDay = cal.get(Calendar.DAY_OF_WEEK);
        int currentDay = 1;
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                //skipping cells before the start day and after the end of the month
                if ((row == 0 && col < startDay - 1) || currentDay > daysInMonth) {
                    continue;
                }
                Button btn = new Button(String.valueOf(currentDay));
                btn.setOnAction(e -> {
                    openDayDialog(Integer.parseInt(btn.getText()), month, year);
                });
                btn.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
                calendarGrid.add(btn, col, row);
                currentDay++;
            }
        }
    }

    public void openDayDialog(int day, int month, int year)
    {

        // Create the dialog
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Tasks for: " + day + "/" + (month + 1) + "/" + year);
        dialog.setHeaderText("Manage your tasks");

        //Add Close button
        ButtonType closeButtonType = new ButtonType("Close", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialog.getDialogPane().getButtonTypes().add(closeButtonType);
        ListView<Task> tasksListView = new ListView<>();
        refreshTaskList(tasksListView, day, month , year);

        // Create layout
        TextField taskContentField = new TextField();
        taskContentField.setPromptText("Description...");

        ComboBox<Integer> priorityBox = new ComboBox<>();
        priorityBox.getItems().addAll(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        priorityBox.getSelectionModel().select(9); // Default priority 10
        Button addButton = new Button("Add Task");


        // Add button and its action
        addButton.setOnAction(e -> {
            String content = taskContentField.getText();
            if (!content.isEmpty()) {

                calendarData.addTask(day, month, year, content, priorityBox.getValue());

                refreshTaskList(tasksListView, day, month, year);
                taskContentField.clear();
            }
        });


        //Remove button and its action
        Button removeButton = new Button("Remove Selected");
        removeButton.setOnAction(e -> {
            Task selected = tasksListView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                MyPriorityQueue<Task> queue = calendarData.getTasks(day, month, year);
                if (queue != null) {
                    queue.remove(selected);
                    refreshTaskList(tasksListView, day, month, year);
                }
            }
        });

        HBox inputRow = new HBox(10, taskContentField, priorityBox, addButton);
        VBox layout = new VBox(10, tasksListView, inputRow, removeButton);
        layout.setPadding(new Insets(20));

        dialog.getDialogPane().setContent(layout);
        dialog.showAndWait();

    }
    private void refreshTaskList(ListView<Task> listView, int day, int month, int year) {
        listView.getItems().clear();
        MyPriorityQueue<Task> queue = calendarData.getTasks(day, month, year);

        if (queue != null) {
            for (Task t : queue) {
                listView.getItems().add(t);
            }
        }
    }




}
