package isd.aims.main.views.admin;

import isd.aims.main.entity.db.dao.Media.MediaDAO;
import isd.aims.main.entity.db.dao.book.BookDAO;
import isd.aims.main.entity.db.dao.dvd.DvdDAO;
import isd.aims.main.entity.db.dao.cd.CdDAO;
import isd.aims.main.entity.media.Book;
import isd.aims.main.entity.media.CD;
import isd.aims.main.entity.media.DVD;
import isd.aims.main.entity.media.Media;
import isd.aims.main.views.BaseForm;
import isd.aims.main.utils.Configs;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.control.Alert;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.sql.Date;
import java.time.LocalDate;

public class ManageMedia extends BaseForm {

    @FXML private ImageView aimsImage;
    @FXML private Pane formContainer;
    @FXML private GridPane bookForm;
    @FXML private GridPane dvdForm;
    @FXML private GridPane cdForm;

    // ==== BOOK ====
    @FXML private TextField mediaType, mediaCategory, mediaPrice, mediaQuantity, mediaTitle, mediaValue, mediaImageUrl;
    @FXML private TextField bookAuthor, bookCoverType, bookPublisher, bookPages, bookLanguage, bookCategory;
    @FXML private DatePicker bookPublishDate;

    // ==== DVD ====
    @FXML private TextField mediaTypeDVD, mediaCategoryDVD, mediaPriceDVD, mediaQuantityDVD, mediaTitleDVD, mediaValueDVD, mediaImageUrlDVD;
    @FXML private TextField dvdDiscType, dvdDirector, dvdRuntime, dvdStudio, dvdSubtitle, dvdFilmType;
    @FXML private DatePicker dvdReleaseDate;

    // ==== CD ====
    @FXML private TextField mediaTypeCD, mediaCategoryCD, mediaPriceCD, mediaQuantityCD, mediaTitleCD, mediaValueCD, mediaImageUrlCD;
    @FXML private TextField cdArtist, cdRecordLabel, cdMusicType;
    @FXML private DatePicker cdReleaseDate;

    private Stage thisStage;

    public ManageMedia(Stage stage) throws IOException {
        super(stage, Configs.ADMIN_PRODUCT_PATH);
        thisStage = stage;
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
    private void showBookForm(ActionEvent event) {
        bookForm.setVisible(true);
        dvdForm.setVisible(false);
        cdForm.setVisible(false);
    }

    @FXML
    private void showDVDForm(ActionEvent event) {
        bookForm.setVisible(false);
        dvdForm.setVisible(true);
        cdForm.setVisible(false);
    }

    @FXML
    private void showCDForm(ActionEvent event) {
        bookForm.setVisible(false);
        dvdForm.setVisible(false);
        cdForm.setVisible(true);
    }

    // =============== CHOOSE IMAGE ===============
    @FXML
    private void chooseBookImage(ActionEvent event) {
        String fileName = mediaTitle.getText();
        if (fileName == null || fileName.isEmpty()) {
            showAlert("Vui lòng nhập Title sách trước khi chọn ảnh!");
            return;
        }
        String relativePath = chooseAndCopyImage("book", fileName);
        if (relativePath != null) {
            mediaImageUrl.setText(relativePath);
        }
    }

    @FXML
    private void chooseDVDImage(ActionEvent event) {
        String fileName = mediaTitleDVD.getText();
        if (fileName == null || fileName.isEmpty()) {
            showAlert("Vui lòng nhập Title DVD trước khi chọn ảnh!");
            return;
        }
        String relativePath = chooseAndCopyImage("dvd", fileName);
        if (relativePath != null) {
            mediaImageUrlDVD.setText(relativePath);
        }
    }

    @FXML
    private void chooseCDImage(ActionEvent event) {
        String fileName = mediaTitleCD.getText();
        if (fileName == null || fileName.isEmpty()) {
            showAlert("Vui lòng nhập Title CD trước khi chọn ảnh!");
            return;
        }
        String relativePath = chooseAndCopyImage("cd", fileName);
        if (relativePath != null) {
            mediaImageUrlCD.setText(relativePath);
        }
    }

    private String chooseAndCopyImage(String mediaTypeFolder, String fileNameNoExt) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Chọn ảnh");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif")
        );
        File selectedFile = fileChooser.showOpenDialog(thisStage);
        if (selectedFile != null) {
            try {
                String ext = "";
                int dotIdx = selectedFile.getName().lastIndexOf('.');
                if (dotIdx != -1) ext = selectedFile.getName().substring(dotIdx);

                String destFileName = fileNameNoExt + ext;
                String imagesDir = "src/main/resources/isd/aims/main/fxml/images/" + mediaTypeFolder;
                File dir = new File(imagesDir);
                if (!dir.exists()) dir.mkdirs();

                File destFile = new File(dir, destFileName);
                Files.copy(selectedFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

                return "images/" + mediaTypeFolder + "/" + destFileName;
            } catch (IOException e) {
                e.printStackTrace();
                showAlert("Lỗi khi copy ảnh: " + e.getMessage());
            }
        }
        return null;
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    // =============== SAVE BOOK ===============
    @FXML
    private void saveBook(ActionEvent event) {
        try {
            String type = mediaType.getText();
            String category = mediaCategory.getText();
            int price = Integer.parseInt(mediaPrice.getText());
            int quantity = Integer.parseInt(mediaQuantity.getText());
            String title = mediaTitle.getText();
            int value = Integer.parseInt(mediaValue.getText());
            String imageUrl = mediaImageUrl.getText();

            String author = bookAuthor.getText();
            String coverType = bookCoverType.getText();
            String publisher = bookPublisher.getText();
            LocalDate publishDate = bookPublishDate.getValue();
            int numOfPages = Integer.parseInt(bookPages.getText());
            String language = bookLanguage.getText();
            String bookCategoryStr = bookCategory.getText();

            // 1. Insert Media
            Media media = new Media(0, title, category, price, quantity, type);
            media.setValue(value);
            media.setImageURL(imageUrl);
            Media inserted = MediaDAO.getInstance().add(media);

            // 2. Insert Book
            Book book = new Book(inserted.getId(), title, category, price, quantity, type, author, coverType, publisher,
                    Date.valueOf(publishDate), numOfPages, language, bookCategoryStr);
            BookDAO.getInstance().add(book);

            showAlert("Đã lưu sách thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Lỗi khi lưu sách: " + e.getMessage());
        }
    }

    // =============== SAVE DVD ===============
    @FXML
    private void saveDVD(ActionEvent event) {
        try {
            String type = mediaTypeDVD.getText();
            String category = mediaCategoryDVD.getText();
            int price = Integer.parseInt(mediaPriceDVD.getText());
            int quantity = Integer.parseInt(mediaQuantityDVD.getText());
            String title = mediaTitleDVD.getText();
            int value = Integer.parseInt(mediaValueDVD.getText());
            String imageUrl = mediaImageUrlDVD.getText();

            String discType = dvdDiscType.getText();
            String director = dvdDirector.getText();
            int runtime = Integer.parseInt(dvdRuntime.getText());
            String studio = dvdStudio.getText();
            String subtitle = dvdSubtitle.getText();
            LocalDate releasedDate = dvdReleaseDate.getValue();
            String filmType = dvdFilmType.getText();

            Media media = new Media(0, title, category, price, quantity, type);
            media.setValue(value);
            media.setImageURL(imageUrl);
            Media inserted = MediaDAO.getInstance().add(media);

            DVD dvd = new DVD(inserted.getId(), title, category, price, quantity, type, discType, director, runtime, studio, subtitle, Date.valueOf(releasedDate), filmType);
            DvdDAO.getInstance().add(dvd);

            showAlert("Đã lưu DVD thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Lỗi khi lưu DVD: " + e.getMessage());
        }
    }

    // =============== SAVE CD ===============
    @FXML
    private void saveCD(ActionEvent event) {
        try {
            String type = mediaTypeCD.getText();
            String category = mediaCategoryCD.getText();
            int price = Integer.parseInt(mediaPriceCD.getText());
            int quantity = Integer.parseInt(mediaQuantityCD.getText());
            String title = mediaTitleCD.getText();
            int value = Integer.parseInt(mediaValueCD.getText());
            String imageUrl = mediaImageUrlCD.getText();

            String artist = cdArtist.getText();
            String recordLabel = cdRecordLabel.getText();
            String musicType = cdMusicType.getText();
            LocalDate releasedDate = cdReleaseDate.getValue();

            Media media = new Media(0, title, category, price, quantity, type);
            media.setValue(value);
            media.setImageURL(imageUrl);
            Media inserted = MediaDAO.getInstance().add(media);

            CD cd = new CD(inserted.getId(), title, category, price, quantity, type, artist, recordLabel, musicType, Date.valueOf(releasedDate));
            CdDAO.getInstance().add(cd);

            showAlert("Đã lưu CD thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Lỗi khi lưu CD: " + e.getMessage());
        }
    }
}
