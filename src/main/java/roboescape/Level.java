package roboescape;

import javafx.scene.Node;
import javafx.scene.layout.Pane;

import java.util.ArrayList;
import java.util.List;

public class Level implements LevelComponent {
    private List<LevelComponent> children = new ArrayList<>();
    private Pane node = new Pane();

    public void add(LevelComponent comp) {
        children.add(comp);
        node.getChildren().add(comp.getNode());
    }

    public void remove(LevelComponent comp) {
        children.remove(comp);
        node.getChildren().remove(comp.getNode());
    }

    @Override
    public void update(long now) {
        for (LevelComponent c : children) c.update(now);
    }

    @Override
    public Node getNode() {
        return node;
    }
}
