package roboescape;

import javafx.scene.image.ImageView;

public interface EnemyStrategy {
    void move(Enemy enemy, ImageView playerView);
}
