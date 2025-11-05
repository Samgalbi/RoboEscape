package roboescape;

import javafx.scene.image.ImageView;

public class ChaseStrategy implements EnemyStrategy {
    private double speed = 1.4;

    @Override
    public void move(Enemy enemy, ImageView playerView) {
        double px = playerView.getTranslateX() + playerView.getFitWidth()/2.0;
        double py = playerView.getTranslateY() + playerView.getFitHeight()/2.0;
        double ex = enemy.getCenterX();
        double ey = enemy.getCenterY();
        double dx = px - ex;
        double dy = py - ey;
        double len = Math.sqrt(dx*dx + dy*dy);
        if (len > 0.1) {
            dx /= len; dy /= len;
            enemy.setCenter(ex + dx * speed, ey + dy * speed);
        }
    }
}
