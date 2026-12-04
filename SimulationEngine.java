import java.util.List;

public class SimulationEngine {

    public void step(List<PhysicsBody> bodies,double dt) {
        for (PhysicsBody body: bodies) {
            body.updatePosition(dt);
        }

        for (int i=0; i < bodies.size(); i++) {
            PhysicsBody bodyA = bodies.get(i);
            for (int j = 0; j < bodies.size(); j++) {
                if (i != j) {
                    PhysicsBody bodyB = bodies.get(j);
                    bodyA.addAcceleration(bodyA.calcGravityFrom(bodyB));
                }
            }
        }

        for (PhysicsBody body: bodies) {
            body.updateVelocity(dt);
        }

        for (PhysicsBody body : bodies) {
            body.resetAcceleration();
        }
        return bodies;
    }
}