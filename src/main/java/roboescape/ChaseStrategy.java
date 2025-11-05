package roboescape;

import javafx.scene.shape.Circle;

public class ChaseStrategy implements EnemyStrategy {

    @Override
    public void move(Enemy enemy, Circle player) {
        double dx = player.getCenterX() - enemy.getX();
        double dy = player.getCenterY() - enemy.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance > 1) {
            dx /= distance;
            dy /= distance;
            enemy.setPosition(enemy.getX() + dx * 1.5, enemy.getY() + dy * 1.5);
        }
    }
}
