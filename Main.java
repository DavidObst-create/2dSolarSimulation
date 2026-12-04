import java.util.ArrayList;
import java.util.List;

public class Main {
    List<PhysicsBody> bodies = new ArrayList<>();
    SimulationCanvas canvas;
    SimulationEngine engine;

    public void run() {
        while(true) {
            engine.step(bodies, 1);
            canvas.update();
        }
    }
/*
The basic sequence that will need to be followed every tick will be
1. updatePosition
    - will use the previous acceleration as the basis for calculating the new positions for each body in the list of bodies
2. updateAcceleration
    -this will use calculateGravityFrom in a nested for loop, iterating over each physicsbody for each body,
      aggregating the gravitational pulls exerted by each body into a final new acceleration/vector
3. updateVelocity
4. reset acceleration
 */
    //Key Methods
}