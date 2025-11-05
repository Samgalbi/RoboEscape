package roboescape;

import javafx.animation.AnimationTimer;
import javafx.geometry.Bounds;
import javafx.scene.Scene;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class PlayingState implements GameState {
    private Stage stage;
    private Scene scene;
    private Pane root;
    private ImageView playerView;
    private List<Enemy> enemies = new ArrayList<>();
    private List<Bullet> bullets = new ArrayList<>();
    private Set<KeyCode> keys = new HashSet<>();
    private AnimationTimer timer;
    private int score = 0;
    private int playerHp = 3;
    private Rectangle energyBar;

    public PlayingState(Stage stage) { this.stage = stage; }

    @Override
    public void enter() {
        root = new Pane();
        root.setPrefSize(800, 600);

        // background neon gradient + grid overlay (simple)
        Stop[] stops = new Stop[]{ new Stop(0, Color.web("#000010")), new Stop(1, Color.web("#001a0a")) };
        LinearGradient g = new LinearGradient(0,0,1,1,true, CycleMethod.NO_CYCLE, stops);
        root.setBackground(new Background(new BackgroundFill(g, null, null)));
        addTronGrid(root);

        // player sprite
        Image pimg = null;
        try { pimg = new Image(getClass().getResourceAsStream("/images/player.png")); } catch (Exception ex) {}
        if (pimg != null) {
            playerView = new ImageView(pimg);
            playerView.setFitWidth(48); playerView.setFitHeight(48);
            playerView.setTranslateX(400 - 24); playerView.setTranslateY(300 - 24);
        } else {
            playerView = new ImageView();
            playerView.setTranslateX(400); playerView.setTranslateY(300);
        }
        DropShadow glow = new DropShadow(30, Color.web("#00ffcc"));
        playerView.setEffect(glow);

        // enemies
        enemies.clear();
        enemies.add(new Enemy(150,150,new PatrolStrategy()));
        enemies.add(new Enemy(650,150,new PatrolStrategy()));
        enemies.add(new Enemy(150,450,new ChaseStrategy()));
        enemies.forEach(e -> {
            // tweak look if image present
            ImageView v = e.getView();
            if (v.getImage()!=null) { v.setFitWidth(44); v.setFitHeight(44); }
            root.getChildren().add(e.getView());
        });

        // HUD energy bar
        energyBar = new Rectangle(200, 12, Color.web("#00ff88"));
        energyBar.setTranslateX(10); energyBar.setTranslateY(10);
        root.getChildren().addAll(playerView, energyBar);

        scene = new Scene(root);
        setupInput();
        stage.setScene(scene);
        stage.show();

        // game loop
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                update(now);
            }
        };
        timer.start();
    }

    private void addTronGrid(Pane root) {
        // simple moving horizontal lines for effect
        for (int y=0; y<12; y++) {
            Rectangle line = new Rectangle(0, y*60, 800, 2);
            line.setFill(Color.web("#002f18"));
            line.setOpacity(0.5);
            root.getChildren().add(line);
            // animate manually in game loop by shifting translateY
            line.setUserData( (double)(y*60) ); // store base pos
        }
    }

    private void setupInput() {
        scene.addEventHandler(KeyEvent.KEY_PRESSED, e -> keys.add(e.getCode()));
        scene.addEventHandler(KeyEvent.KEY_RELEASED, e -> keys.remove(e.getCode()));

        // fire on space pressed (single shot)
        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.SPACE) {
                fireBullet();
            }
            // escape to menu
            if (e.getCode() == KeyCode.ESCAPE) {
                stopTimer();
                Game.getInstance(stage).setState(new MenuState(stage));
            }
        });
    }

    private void fireBullet() {
        // bullet start at player center
        double px = playerView.getTranslateX() + (playerView.getImage()!=null ? playerView.getFitWidth()/2.0 : 0);
        double py = playerView.getTranslateY() + (playerView.getImage()!=null ? playerView.getFitHeight()/2.0 : 0);
        // direction: towards mouse? simple: forward to right for demo, or use last movement
        // we'll shoot to the right by default
        Bullet b = new Bullet(px, py, 1, 0);
        bullets.add(b);
        root.getChildren().add(b.getView());
    }

    private void update(long now) {
        // move grid lines subtly
        for (javafx.scene.Node n : root.getChildren()) {
            Object ud = n.getUserData();
            if (ud instanceof Double base) {
                double newY = (Double)n.getTranslateY() + 0.5;
                if (newY > 800) newY -= 800;
                n.setTranslateY(newY);
            }
        }

        // player movement
        double speed = 3.2;
        double dx=0, dy=0;
        if (keys.contains(KeyCode.UP) || keys.contains(KeyCode.W)) dy -= speed;
        if (keys.contains(KeyCode.DOWN) || keys.contains(KeyCode.S)) dy += speed;
        if (keys.contains(KeyCode.LEFT) || keys.contains(KeyCode.A)) dx -= speed;
        if (keys.contains(KeyCode.RIGHT) || keys.contains(KeyCode.D)) dx += speed;
        playerView.setTranslateX(playerView.getTranslateX() + dx);
        playerView.setTranslateY(playerView.getTranslateY() + dy);

        // update enemies behavior
        for (Enemy e : enemies) e.behave(playerView);

        // update bullets and collisions
        Iterator<Bullet> bit = bullets.iterator();
        while (bit.hasNext()) {
            Bullet b = bit.next();
            b.update();
            if (!b.isAlive()) {
                root.getChildren().remove(b.getView());
                bit.remove();
                continue;
            }
            // check collision with enemies
            Iterator<Enemy> eit = enemies.iterator();
            while (eit.hasNext()) {
                Enemy en = eit.next();
                if (b.getBounds().intersects(en.getBounds())) {
                    en.hurt(1);
                    b.destroy();
                    root.getChildren().remove(b.getView());
                    bit.remove();
                    if (en.isDead()) {
                        // remove enemy
                        root.getChildren().remove(en.getView());
                        eit.remove();
                        score += 100;
                    }
                    break;
                }
            }
        }

        // enemy-player collision => damage
        Bounds playerBounds = playerView.getBoundsInParent();
        for (Enemy e : new ArrayList<>(enemies)) {
            if (playerBounds.intersects(e.getBounds())) {
                // damage and knockback simple
                playerHp--;
                // small flash or move player back
                playerView.setTranslateX(playerView.getTranslateX() - 20);
                if (playerHp <= 0) {
                    // game over
                    stopTimer();
                    Game.getInstance(stage).setState(new GameOverState(stage, score));
                    return;
                }
            }
        }

        // update HUD energy bar (example)
        double energyWidth = Math.max(0, 200 - (score/5.0));
        energyBar.setWidth(energyWidth);
    }

    private void stopTimer() {
        if (timer != null) timer.stop();
    }

    @Override public void update() {}
    @Override public void exit() { stopTimer(); }
}
