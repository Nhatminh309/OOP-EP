package isd.aims.main.views.admin;

import isd.aims.main.entity.report.ProfitReportRow;
import isd.aims.main.entity.db.dao.report.ReportDAO;
import isd.aims.main.utils.Configs;
import isd.aims.main.views.BaseForm;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class ProfitReportForm extends BaseForm {
    @FXML private ImageView aimsImage;
    @FXML private DatePicker startDatePicker, endDatePicker;
    @FXML private Label resultLabel;
    @FXML private TableView<ProfitReportRow> profitTable;
    @FXML private TableColumn<ProfitReportRow, Integer> idCol;
    @FXML private TableColumn<ProfitReportRow, String> titleCol;
    @FXML private TableColumn<ProfitReportRow, Integer> priceCol;
    @FXML private TableColumn<ProfitReportRow, Integer> valueCol;
    @FXML private TableColumn<ProfitReportRow, Integer> qtyCol;
    @FXML private TableColumn<ProfitReportRow, Integer> profitCol;

    public ProfitReportForm(Stage stage) throws IOException {
        super(stage, Configs.ADMIN_STATISTICS_PATH);
        aimsImage.setOnMouseClicked(e -> {
            BaseForm adminHome = null;
            try {
                adminHome = new AdminHome(stage);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            adminHome.show();
        });
    }

    @FXML
    private void initialize() {
        profitTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        idCol.setCellValueFactory(c -> new javafx.beans.property.SimpleIntegerProperty(c.getValue().getId()).asObject());
        titleCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getTitle()));
        priceCol.setCellValueFactory(c -> new javafx.beans.property.SimpleIntegerProperty(c.getValue().getPrice()).asObject());
        valueCol.setCellValueFactory(c -> new javafx.beans.property.SimpleIntegerProperty(c.getValue().getValue()).asObject());
        qtyCol.setCellValueFactory(c -> new javafx.beans.property.SimpleIntegerProperty(c.getValue().getQty()).asObject());
        profitCol.setCellValueFactory(c -> new javafx.beans.property.SimpleIntegerProperty(c.getValue().getProfit()).asObject());
    }

    @FXML
    public void onCalcProfit() {
        LocalDate start = startDatePicker.getValue();
        LocalDate end = endDatePicker.getValue();
        if (start == null || end == null) {
            resultLabel.setText("Vui lòng chọn ngày bắt đầu và ngày kết thúc!");
            profitTable.setItems(FXCollections.observableArrayList());
            return;
        }
        List<ProfitReportRow> rows = ReportDAO.getProfitRows(start, end);
        profitTable.setItems(FXCollections.observableArrayList(rows));
        int total = rows.stream().mapToInt(ProfitReportRow::getProfit).sum();
        resultLabel.setText("Tổng lợi nhuận: " + total + " VNĐ");
    }
}
