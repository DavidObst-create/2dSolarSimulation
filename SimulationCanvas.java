public class SimulationCanvas {
    public SimulationCanvas(int width int height) {

    }
    public void drawBodies(List<PhysicsBody> bodies, SimulationCanvas canvas) {
        for (PhysicsBody body: bodies) {
            canvas.draw(body.getPosition());
        }
    }
    public void draw(PhysicsBody body) {

    }
}