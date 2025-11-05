package roboescape;

public interface LevelComponent {
    void update(long now);
    // render handled by JavaFX nodes, so here we can expose the node if needed
    javafx.scene.Node getNode();
}
