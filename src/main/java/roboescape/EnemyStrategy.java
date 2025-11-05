package roboescape;

import javafx.scene.shape.Circle;

public interface EnemyStrategy {
    void move(Enemy enemy, Circle player);
}
