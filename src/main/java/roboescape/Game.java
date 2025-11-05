package roboescape;

import javafx.stage.Stage;

public class Game {

    private static Game instance;
    private GameState currentState;
    private Stage stage;

    private Game(Stage stage) {
        this.stage = stage;
    }

    public static Game getInstance(Stage stage) {
        if (instance == null) {
            instance = new Game(stage);
        }
        return instance;
    }

    public void setState(GameState newState) {
        if (currentState != null) {
            currentState.exit();
        }
        currentState = newState;
        currentState.enter();
    }

    public void update() {
        if (currentState != null) {
            currentState.update();
        }
    }
}
