package roboescape;

public class SpeedBoost {
    private Player player;
    private double prevStep;
    private long appliedAt;
    private long durationNanos = 3_000_000_000L; // 3s

    public SpeedBoost(Player player) {
        this.player = player;
    }

    public void apply() {
        prevStep = player.getStep();
        player.setStep(prevStep * 2.0);
        appliedAt = System.nanoTime();
    }

    public void update(long now) {
        if (appliedAt != 0 && now - appliedAt > durationNanos) {
            remove();
            appliedAt = 0;
        }
    }

    public void remove() {
        player.setStep(prevStep);
    }
}
