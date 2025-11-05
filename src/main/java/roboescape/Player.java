package roboescape;

public class Player {
    private double x = 200;
    private double y = 150;
    private double step = 10.0;
    private PlayerState state;

    public Player() {
        this.state = new IdleState(this);
    }

    public void setState(PlayerState s) {
        this.state = s;
    }

    // dx,dy sont vecteurs directionnels normalisés (ex : -1,0 ou 0,1 ou diagonales)
    public void move(double dx, double dy) {
        this.x += dx * step;
        this.y += dy * step;
        // bornes simples pour rester dans la fenêtre 0..400 / 0..300
        if (x < 0) x = 0;
        if (x > 400) x = 400;
        if (y < 0) y = 0;
        if (y > 300) y = 300;
    }

    public void update() {
        if (state != null) state.update();
    }

    public double getX() { return x; }
    public double getY() { return y; }

    public double getStep() { return step; }
    public void setStep(double step) { this.step = step; }
}
