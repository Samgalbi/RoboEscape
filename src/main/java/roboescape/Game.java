package roboescape;

import javafx.stage.Stage;

public class Game {
    private static Game instance;
    private Stage stage;
    private GameState currentState;

    private Game(Stage stage) {
        this.stage = stage;
    }

    // Singleton : obtient ou crée l'instance
    public static Game getInstance(Stage stage) {
        if (instance == null) {
            instance = new Game(stage);
        }
        return instance;
    }

    // Change l’état courant du jeu
    public void setState(GameState newState) {
        if (currentState != null) {
            currentState.exit();
        }
        currentState = newState;
        currentState.enter();
    }

    public GameState getCurrentState() {
        return currentState;
    }

    public Stage getStage() {
        return stage;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }
}
