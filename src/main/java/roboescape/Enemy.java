package roboescape;

import javafx.scene.shape.Circle;

public class Enemy {
    private Circle shape;
    private EnemyStrategy strategy;

    public Enemy(double x, double y, EnemyStrategy strategy) {
        this.shape = new Circle(x, y, 15);
        this.strategy = strategy;
    }

    public void update(Circle player) {
        strategy.move(this, player);
    }

    public Circle getShape() {
        return shape;
    }

    public double getX() {
        return shape.getCenterX();
    }

    public double getY() {
        return shape.getCenterY();
    }

    public void setPosition(double x, double y) {
        shape.setCenterX(x);
        shape.setCenterY(y);
    }
}
