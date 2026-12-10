import java.awt.Graphics;
import java.awt.Color;
public class Obstacle {

    Obstacle[] obs = new Obstacle[4];

    int y;

    public Obstacle(int y) {
        this.y = y;
        
    }

    // Method or separate constructor to populate the array
    public void createObstacles(Graphics g) {

        for (int i = 0; i < obs.length; i++) {
            obs[i] = new Obstacle(100 + 120 * i);
        }
        

        for (Obstacle each : obs) {
            g.setColor(Color.WHITE);
            g.fillRect(375, each.y, 25, 40);
        }
    }

    



}