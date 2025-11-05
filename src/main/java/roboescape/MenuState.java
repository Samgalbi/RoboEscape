package roboescape;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MenuState implements GameState {

    private Stage stage;

    public MenuState(Stage stage) {
        this.stage = stage;
    }

    public MenuState() {

    }

    @Override
    public void enter() {
        VBox layout = new VBox(20);
        layout.setStyle("-fx-alignment: center; -fx-padding: 50;");
        Button playButton = new Button("▶ Jouer");
        playButton.setOnAction(e -> {
            Game.getInstance(stage).setState(new PlayingState(stage));
        });

        layout.getChildren().addAll(playButton);
        Scene scene = new Scene(layout, 400, 300);
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void update() {
        // Pas encore de logique de mise à jour ici
    }

    @Override
    public void exit() {
        // Nettoyage si besoin
    }
}
