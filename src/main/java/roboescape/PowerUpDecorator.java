package roboescape;

import javafx.scene.Node;

public abstract class PowerUpDecorator implements LevelComponent {
    protected Player player;
    protected LevelComponent inner; // optional, if decorating a node

    public PowerUpDecorator(Player p) {
        this.player = p;
    }

    // applique l'effet
    public abstract void apply();

    // retire l'effet (après durée)
    public abstract void remove();

    @Override
    public javafx.scene.Node getNode() {
        return inner != null ? inner.getNode() : null;
    }

    @Override
    public void update(long now) {
        // default no-op
    }
}
