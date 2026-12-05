import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;

public class SimulationCanvas extends JPanel {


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