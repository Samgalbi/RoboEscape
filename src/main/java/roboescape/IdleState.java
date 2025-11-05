package roboescape;

public class IdleState implements PlayerState {

    private Player player;

    public IdleState(Player player) {
        this.player = player;
    }

    @Override
    public void update() {
        // aucun comportement particulier en idle pour le moment
    }
}
