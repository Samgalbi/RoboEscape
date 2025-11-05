package roboescape;

import javafx.geometry.Bounds;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Enemy {
    private ImageView view;
    private double speed = 1.6;
    private EnemyStrategy strategy;
    private int hp = 3; // vie

    // fallback center coords if image missing
    public Enemy(double x, double y, EnemyStrategy strategy) {
        this.strategy = strategy;
        Image img = loadImage("/images/enemy.png");
        if (img != null) {
            view = new ImageView(img);
            view.setFitWidth(48);
            view.setFitHeight(48);
            view.setTranslateX(x - 24);
            view.setTranslateY(y - 24);
        } else {
            // fallback to circle if no image
            Circle c = new Circle(x, y, 15, Color.CRIMSON);
            view = new ImageView();
            view.setUserData(c); // store circle for rendering fallback
            // we won't display ImageView; PlayingState checks getNode and handles fallback
            // but keep center values in properties below via helper methods
            view.setTranslateX(x);
            view.setTranslateY(y);
        }
    }

    private Image loadImage(String path) {
        try {
            return new Image(getClass().getResourceAsStream(path));
        } catch (Exception ex) {
            return null;
        }
    }

    public void update(Circle playerCircle) {
        // for backward compatibility; not used by new APIs
    }

    // used by strategies
    public double getCenterX() {
        if (view.getImage() != null) return view.getTranslateX() + view.getFitWidth()/2.0;
        return view.getTranslateX();
    }
    public double getCenterY() {
        if (view.getImage() != null) return view.getTranslateY() + view.getFitHeight()/2.0;
        return view.getTranslateY();
    }
    public void setCenter(double x, double y) {
        if (view.getImage() != null) {
            view.setTranslateX(x - view.getFitWidth()/2.0);
            view.setTranslateY(y - view.getFitHeight()/2.0);
        } else {
            view.setTranslateX(x);
            view.setTranslateY(y);
        }
    }

    public ImageView getView() { return view; }

    public double getSpeed() { return speed; }
    public void setSpeed(double s) { this.speed = s; }

    public void setStrategy(EnemyStrategy s) { this.strategy = s; }

    public void behave(ImageView playerView) {
        if (strategy != null) strategy.move(this, playerView);
    }

    public Bounds getBounds() {
        if (view.getImage() != null)
            return view.getBoundsInParent();
        else {
            // fallback: construct bounds from translateX/Y and 30px size
            return new javafx.geometry.BoundingBox(view.getTranslateX()-15, view.getTranslateY()-15, 30, 30);
        }
    }

    public int getHp() { return hp; }
    public void hurt(int dmg) { hp -= dmg; }
    public boolean isDead() { return hp <= 0; }
}
