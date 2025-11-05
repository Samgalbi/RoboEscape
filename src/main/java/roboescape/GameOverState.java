package roboescape;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GameOverState implements GameState {
    private Stage stage;
    private int finalScore;

    public GameOverState(Stage stage, int finalScore) {
        this.stage = stage;
        this.finalScore = finalScore;
    }

    @Override
    public void enter() {
        Label title = new Label("GAME OVER");
        title.setStyle("-fx-font-size:36px; -fx-text-fill:#ff4466;");
        Label score = new Label("Score: " + finalScore);
        Button retry = new Button("Retry");
        Button menu = new Button("Menu");

        retry.setOnAction(e -> Game.getInstance(stage).setState(new PlayingState(stage)));
        menu.setOnAction(e -> Game.getInstance(stage).setState(new MenuState(stage)));

        VBox root = new VBox(20, title, score, retry, menu);
        root.setAlignment(Pos.CENTER);
        Scene sc = new Scene(root, 800, 600);
        stage.setScene(sc);
        stage.show();
    }

    @Override public void update() {}
    @Override public void exit() {}
}
