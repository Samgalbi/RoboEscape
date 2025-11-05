package roboescape;

import javafx.scene.shape.Circle;

public class PatrolStrategy implements EnemyStrategy {
    private double dx = 2;
    private double dy = 2;

    @Override
    public void move(Enemy enemy, Circle player) {
        double newX = enemy.getX() + dx;
        double newY = enemy.getY() + dy;

        // rebond simple sur les bords
        if (newX < 20 || newX > 780) dx *= -1;
        if (newY < 20 || newY > 580) dy *= -1;

        enemy.setPosition(newX, newY);
    }
}
