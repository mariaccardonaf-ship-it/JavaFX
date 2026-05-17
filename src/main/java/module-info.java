module com.example.empresajfx {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.empresajfx to javafx.fxml;
    exports com.example.empresajfx;
    exports com.example.empresajfx.viewController;
    opens com.example.empresajfx.viewController to javafx.fxml;

}
