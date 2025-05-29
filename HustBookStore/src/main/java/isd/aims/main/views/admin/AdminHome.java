package isd.aims.main.views.admin;

import isd.aims.main.utils.Configs;
import isd.aims.main.views.BaseForm;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import java.io.IOException;

public class AdminHome extends BaseForm {

    @FXML private ImageView aimsImage;
    @FXML private Button btnProduct;
    @FXML private Button btnCost;
    @FXML private Button btnStatistics;
    @FXML private StackPane contentPane;
    @FXML private Pane productPane;
    @FXML private Pane costPane;
    @FXML private Pane reportPane;

    private Node productView;
    private Node costView;
    private Node statisticsView;

    public AdminHome(Stage stage) throws IOException {
        super(stage, Configs.ADMIN_HOME_PATH);
        aimsImage.setOnMouseClicked(e -> {
            homeScreenHandler.show();
        });
    }

    /** Show the Admin interface */
    @FXML
    private void initialize() {
        try {
            // Load trước các view con
            productView = FXMLLoader.load(getClass().getResource(Configs.ADMIN_PRODUCT_PATH));
            costView = FXMLLoader.load(getClass().getResource(Configs.ADMIN_COST_PATH));
            statisticsView = FXMLLoader.load(getClass().getResource(Configs.ADMIN_STATISTICS_PATH));
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Mặc định hiển thị sản phẩm
        showView(productView);

        // Gắn handler cho các nút
        btnProduct.setOnAction(e -> showView(productView));
        btnCost.setOnAction(e -> showView(costView));
        btnStatistics.setOnAction(e -> showView(statisticsView));
    }
    private void showView(Node view) {
        contentPane.getChildren().setAll(view);
    }
}


