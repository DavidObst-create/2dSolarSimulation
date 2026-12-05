import java.awt.Color;

public abstract class PhysicsBody {

    protected Vector2d pAccel;
    protected Vector2d cAccel;
    protected Vector2d position;
    protected double mass;
    protected Vector2d velocity;
    protected int diameter;
    protected Color color;
    public static final double G = 6.67430e-11;

    public PhysicsBody(Vector2d pAccel, Vector2d cAccel, Vector2d position, double mass, Vector2d velocity, int diamter, Color color) {
        this.pAccel = pAccel;
        this.cAccel = cAccel;
        this.position = position;
        this.mass = mass;
        this.velocity = velocity;
        this.diameter = diameter;
        this.color = color;
    }

    public Vector2d getpAccel() {
        return pAccel;
    }
    public void setpAccel(Vector2d pAccel) {
        this.pAccel = pAccel;
    }

    public Vector2d getcAccel() {
        return cAccel;
    }
    public void setcAccel(Vector2d cAccel) {
        this.cAccel = cAccel;
    }

    public Vector2d getVelocity() {
        return velocity;
    }
    public void setVelocity(Vector2d velocity) {
        this.velocity = velocity;
    }

    public double getMass() {
        return mass;
    }
    public void setMass(double mass) {
        this.mass = mass;
    }

    public Vector2d getPosition() {
        return position;
    }
    public void setPosition(Vector2d position) {
        this.position = position;
    }


    public int getDiameter() {
        return diameter;
    }
    public void setDiameter(int diameter) {
        this.diameter = diameter;
    }

    public Color getColor() {
        return color;
    }
    public void setColor(Color color) {
        this.color = color;
    }


    public void addAcceleration(Vector2d accel) {
        this.cAccel = this.cAccel.add(accel);
    }

    public void resetAcceleration() {
        this.pAccel = this.cAccel; //set previous to current
        this.cAccel = new Vector2d(0, 0); // set current to null in preparation for the next tick
    }
    // Velocity verlet integration
    // First, position position is updated according to the deltaTime value
    public void updatePosition(double dt) {
        this.position = this.position     //  (vec{x}(t+dt)= vec{x}(t)
                .add(this.velocity.scale(dt))  //   +vec{v}(t)dt +
                .add(this.pAccel.scale(0.5 * dt * dt));  // 1/2 * vec{a}(t)dt^2)
    }
    // then gravity is calculated from the new position
    public Vector2d calcGravityFrom(PhysicsBody other) {
        Vector2d direction = other.getPosition().subtract(this.position);
        double distance = direction.length();
        if (distance ==0) {
            return new Vector2d(0,0);
        }

        double magnitude = G * (other.getMass() / (distance * distance));
        Vector2d acceleration = direction.normalize().scale(magnitude);

        return acceleration;
    }
    // then acceleration is calculated from the new gravity value
    public void updateVelocity(double dt) {
        Vector2d averageAccel = this.pAccel.add(this.cAccel).scale(0.5);     //   (vec{v}(t+Delta_t)= vec{v}(t)+ {vec{a}(t)
        this.velocity = this.velocity.add(averageAccel.scale(dt));     //   ( + vec{a}(t+Delta_t)} ) / 2 * Delta_t
    }
}