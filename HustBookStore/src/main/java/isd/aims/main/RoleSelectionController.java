package isd.aims.main;

import isd.aims.main.utils.Configs;
import isd.aims.main.views.BaseForm;
import isd.aims.main.views.home.HomeForm;
import isd.aims.main.views.admin.AdminHome;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import java.io.IOException;

public class RoleSelectionController {
    @FXML private Button btnUser;
    @FXML private Button btnAdmin;

    @FXML
    private void onUser() throws IOException {
        Stage stage = (Stage) btnUser.getScene().getWindow();
        // Show user home
        HomeForm homeForm = new HomeForm(stage, Configs.HOME_PATH);
        homeForm.show();
    }

    @FXML
    private void onAdmin() throws IOException {
        Stage stage = (Stage) btnAdmin.getScene().getWindow();
        BaseForm adminHome = new BaseForm(stage, Configs.ADMIN_HOME_PATH);
        adminHome.show();
    }
}
