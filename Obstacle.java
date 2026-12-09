import java.awt.Graphics;
import java.awt.Color;
public class Obstacle {

    Obstacle[] obs = new Obstacle[5];

    int x;

    public Obstacle(int x) {
        this.x = x;
    }

    // Method or separate constructor to populate the array
    public void createObstacles(Graphics g) {
        for (int i = 0; i < obs.length; i++) {
            obs[i] = new Obstacle(50 + 50 * i);
        }

        for (Obstacle each : obs) {
            g.setColor(Color.WHITE);
            g.fillRect(each.x, 375, 25, 40);
        }
    }



}