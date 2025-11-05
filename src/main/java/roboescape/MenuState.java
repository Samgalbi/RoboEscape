package roboescape;

import javafx.animation.FadeTransition;
import javafx.animation.FillTransition;
import javafx.animation.Timeline;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MenuState implements GameState {

    private Stage stage;

    public MenuState(Stage stage) {
        this.stage = stage;
    }

    @Override
    public void enter() {
        // === Fond dégradé animé ===
        Stop[] stops = new Stop[]{
                new Stop(0, Color.web("#000011")),
                new Stop(0.5, Color.web("#002244")),
                new Stop(1, Color.web("#000011"))
        };
        LinearGradient gradient = new LinearGradient(
                0, 0, 1, 1, true, javafx.scene.paint.CycleMethod.NO_CYCLE, stops);
        Pane background = new Pane();
        background.setBackground(new Background(
                new BackgroundFill(gradient, null, null)));

        // === Titre principal ===
        Text title = new Text("ROBO ESCAPE");
        title.setFont(Font.font("Consolas", 60));
        title.setFill(Color.web("#00ffcc"));
        DropShadow glow = new DropShadow(30, Color.web("#00ffaa"));
        title.setEffect(glow);

        // Animation de clignotement doux
        FillTransition ft = new FillTransition(Duration.seconds(3), title,
                Color.web("#00ffcc"), Color.web("#66ffff"));
        ft.setAutoReverse(true);
        ft.setCycleCount(Timeline.INDEFINITE);
        ft.play();

        // === Boutons ===
        Button playBtn = createNeonButton("▶ JOUER");
        Button quitBtn = createNeonButton("✖ QUITTER");

        // Action boutons
        playBtn.setOnAction(e -> {
            Game.getInstance(stage).setState(new PlayingState(stage));
        });
        quitBtn.setOnAction(e -> stage.close());

        VBox menuBox = new VBox(25, title, playBtn, quitBtn);
        menuBox.setAlignment(Pos.CENTER);
        menuBox.setPrefSize(800, 600);

        StackPane root = new StackPane(background, menuBox);
        Scene scene = new Scene(root, 800, 600);

        // Effet d’apparition
        FadeTransition fadeIn = new FadeTransition(Duration.seconds(1.5), root);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();

        stage.setScene(scene);
        stage.show();
    }

    private Button createNeonButton(String text) {
        Button btn = new Button(text);
        btn.setFont(Font.font("Consolas", 20));
        btn.setTextFill(Color.web("#00ffcc"));
        btn.setStyle("""
                -fx-background-color: transparent;
                -fx-border-color: #00ffaa;
                -fx-border-width: 2;
                -fx-border-radius: 10;
                -fx-padding: 10 25 10 25;
                -fx-background-radius: 10;
                """);

        DropShadow shadow = new DropShadow(20, Color.web("#00ffcc"));
        btn.setEffect(shadow);

        btn.setOnMouseEntered(e -> {
            btn.setTextFill(Color.WHITE);
            btn.setStyle("""
                    -fx-background-color: #00ffaa20;
                    -fx-border-color: #00ffcc;
                    -fx-border-width: 2;
                    -fx-border-radius: 10;
                    -fx-background-radius: 10;
                    """);
        });

        btn.setOnMouseExited(e -> {
            btn.setTextFill(Color.web("#00ffcc"));
            btn.setStyle("""
                    -fx-background-color: transparent;
                    -fx-border-color: #00ffaa;
                    -fx-border-width: 2;
                    -fx-border-radius: 10;
                    -fx-background-radius: 10;
                    """);
        });
        return btn;
    }

    @Override
    public void update() {}

    @Override
    public void exit() {}
}
