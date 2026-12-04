import java.util.ArrayList;

public class SimulationCanvas {
    public SimulationCanvas(int width, int height) {

    }
    public void drawBodies(List<PhysicsBody> bodies) {
        for (PhysicsBody body: bodies) {
            this.draw(body);
        }
    }
    public void draw(PhysicsBody body) {

    }
}