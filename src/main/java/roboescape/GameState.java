package roboescape;

import javafx.stage.Stage;

public interface GameState {
    void enter();     // quand on entre dans cet état
    void update();    // logique interne (rafraîchissement)
    void exit();      // quand on quitte cet état
}
