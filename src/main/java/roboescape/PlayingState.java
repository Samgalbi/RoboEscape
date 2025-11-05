package roboescape;

import javafx.animation.AnimationTimer;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;

public class PlayingState implements GameState {
    private Stage stage;
    private Scene scene;
    private Circle player;
    private List<Enemy> enemies;
    private double playerSpeed = 4;
    private boolean up, down, left, right;
    private int score = 0;
    private Rectangle energyBar;
    private Label scoreLabel;

    public PlayingState(Stage stage) {
        this.stage = stage;
    }

    @Override
    public void enter() {
        Pane root = new Pane();
        root.setPrefSize(800, 600);

        // === Fond dégradé néon ===
        Stop[] stops = new Stop[] {
                new Stop(0, Color.web("#000000")),
                new Stop(1, Color.web("#002a00"))
        };
        LinearGradient gradient = new LinearGradient(
                0, 0, 1, 1, true, CycleMethod.NO_CYCLE, stops);
        root.setBackground(new Background(new BackgroundFill(gradient, null, null)));

        // === Robot joueur ===
        player = new Circle(400, 300, 15, Color.web("#00ffcc"));
        DropShadow glow = new DropShadow(25, Color.web("#00ffaa"));
        glow.setInput(new DropShadow(10, Color.web("#00ffcc")));
        player.setEffect(glow);

        // === Ennemis ===
        enemies = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            Enemy e = new Enemy(100 + i * 150, 100 + (i % 2) * 200,
                    new PatrolStrategy());
            e.getShape().setFill(Color.web("#ff0044"));
            DropShadow enemyGlow = new DropShadow(20, Color.web("#ff0033"));
            e.getShape().setEffect(enemyGlow);
            enemies.add(e);
        }

        // === HUD futuriste ===
        VBox hud = createHUD();
        root.getChildren().addAll(player);
        enemies.forEach(e -> root.getChildren().add(e.getShape()));
        root.getChildren().add(hud);

        scene = new Scene(root);
        setupControls();
        stage.setScene(scene);
        stage.show();

        startGameLoop();
    }

    private VBox createHUD() {
        Label title = new Label("ROBO ESCAPE");
        title.setTextFill(Color.web("#00ffcc"));
        title.setStyle("-fx-font-size: 22px; -fx-font-family: 'Consolas'; -fx-font-weight: bold;");
        DropShadow glow = new DropShadow(20, Color.web("#00ffaa"));
        title.setEffect(glow);

        scoreLabel = new Label("Score: " + score);
        scoreLabel.setTextFill(Color.web("#88ffcc"));
        scoreLabel.setStyle("-fx-font-size: 16px; -fx-font-family: 'Consolas';");

        // === Barre d’énergie ===
        energyBar = new Rectangle(200, 15, Color.web("#00ff88"));
        energyBar.setArcWidth(10);
        energyBar.setArcHeight(10);
        energyBar.setEffect(new DropShadow(10, Color.web("#00ffaa")));

        VBox hud = new VBox(8, title, scoreLabel, energyBar);
        hud.setPadding(new Insets(10));
        hud.setLayoutX(10);
        hud.setLayoutY(10);
        return hud;
    }

    private void setupControls() {
        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case UP -> up = true;
                case DOWN -> down = true;
                case LEFT -> left = true;
                case RIGHT -> right = true;
            }
        });
        scene.setOnKeyReleased(e -> {
            switch (e.getCode()) {
                case UP -> up = false;
                case DOWN -> down = false;
                case LEFT -> left = false;
                case RIGHT -> right = false;
            }
        });
    }

    private void startGameLoop() {
        new AnimationTimer() {
            @Override
            public void handle(long now) {
                updatePlayer();
                for (Enemy e : enemies) {
                    e.update(player);
                }
                updateHUD();
            }
        }.start();
    }

    private void updatePlayer() {
        double dx = 0, dy = 0;
        if (up) dy -= playerSpeed;
        if (down) dy += playerSpeed;
        if (left) dx -= playerSpeed;
        if (right) dx += playerSpeed;
        player.setCenterX(player.getCenterX() + dx);
        player.setCenterY(player.getCenterY() + dy);
    }

    private void updateHUD() {
        score++;
        scoreLabel.setText("Score: " + score);
        double energy = Math.max(0, 200 - (score / 5.0));
        energyBar.setWidth(energy);
    }

    @Override
    public void update() {}
    @Override
    public void exit() {}
}
