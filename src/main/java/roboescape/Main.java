package roboescape;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        Game game = Game.getInstance(stage);
        game.setState(new MenuState(stage)); // démarre sur le menu
    }

    public static void main(String[] args) {
        launch(args);
    }
}
