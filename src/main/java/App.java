import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage ventana) throws Exception {
        FXMLLoader loader = new FXMLLoader().load();
        BorderPane mainLayout = loader.load();
    }

    public static void main(String[] args) {
    }
}
