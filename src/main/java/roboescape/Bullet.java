package roboescape;

import javafx.geometry.Bounds;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Bullet {
    private ImageView view;
    private double vx, vy;
    private double speed = 8.0;
    private boolean alive = true;

    public Bullet(double startX, double startY, double dirX, double dirY) {
        Image img = null;
        try { img = new Image(getClass().getResourceAsStream("/images/bullet.png")); } catch (Exception e) {}
        if (img != null) {
            view = new ImageView(img);
            view.setFitWidth(12);
            view.setFitHeight(12);
            view.setTranslateX(startX - 6);
            view.setTranslateY(startY - 6);
        } else {
            view = new ImageView();
            view.setTranslateX(startX);
            view.setTranslateY(startY);
        }
        double len = Math.sqrt(dirX*dirX + dirY*dirY);
        if (len == 0) { vx = speed; vy = 0; }
        else { vx = dirX/len * speed; vy = dirY/len * speed; }
    }

    public ImageView getView() { return view; }

    public void update() {
        view.setTranslateX(view.getTranslateX() + vx);
        view.setTranslateY(view.getTranslateY() + vy);
        // if out of bounds mark dead
        if (view.getTranslateX() < -50 || view.getTranslateX() > 900 ||
                view.getTranslateY() < -50 || view.getTranslateY() > 700) {
            alive = false;
        }
    }

    public Bounds getBounds() {
        return view.getBoundsInParent();
    }

    public boolean isAlive() { return alive; }
    public void destroy() { alive = false; }
}
