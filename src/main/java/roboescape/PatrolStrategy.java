package roboescape;

import javafx.scene.image.ImageView;

public class PatrolStrategy implements EnemyStrategy {
    private double dx = 1.2;
    private double dy = 0.8;

    @Override
    public void move(Enemy enemy, ImageView playerView) {
        double x = enemy.getCenterX() + dx;
        double y = enemy.getCenterY() + dy;
        if (x < 30 || x > 770) dx *= -1;
        if (y < 30 || y > 570) dy *= -1;
        enemy.setCenter(x, y);
    }
}
