package isd.aims.main.views.admin;

import isd.aims.main.utils.Configs;
import isd.aims.main.views.BaseForm;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import java.io.IOException;

public class AdminHome extends BaseForm {

    @FXML
    private ImageView aimsImage;

    @FXML
    private Pane contentPane;

    public AdminHome(Stage stage) throws IOException {
        super(stage, Configs.ADMIN_HOME_PATH);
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
    private void handleManageProduct(ActionEvent actionEvent) throws IOException {
        // Giả sử ManageMedia extends BaseForm
        ManageMedia manageMedia = new ManageMedia(stage);
        manageMedia.show();
    }

    @FXML
    private void handleManageCost(ActionEvent actionEvent) throws IOException {

    }

    @FXML
    private void handleStatistics(ActionEvent actionEvent) throws IOException {
        ProfitReportForm reportForm = new ProfitReportForm(stage);
        reportForm.show();
    }
}
