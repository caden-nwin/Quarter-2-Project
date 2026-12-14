import java.awt.Graphics;
import java.awt.Color;
public class Obstacle {

    int y;
    Obstacle[] obs = new Obstacle[4];


    public Obstacle(int y) {
        

        
        this.y = y;

    }

    // Method or separate constructor to populate the array
    public void createObstacles(Graphics g) {

        for (int i = 0; i < obs.length; i++) {
            if (obs[i] == null) {
            obs[i] = new Obstacle(100 + 120 * i);
            }
        }

       

        for (Obstacle each : obs) {
            g.setColor(Color.WHITE);
            g.fillRect(375, each.y, 25, 40);
        }
    }

    public boolean checkSideCollision(int ballX, int ballY) {

        for (Obstacle each : obs) {

            if (ballX >= 350 /* Rectangle's left edge*/ && ballX <= 400 /* right edge */) {

                return true;
            }
        }

        return false;
    }

    public boolean checkTopCollision(int ballX, int ballY) {
        for (Obstacle each : obs) {

            if (ballY+25 >= each.y /* obstacle top */ && ballY <= each.y + 40 /*obstacle bottom */) {
                return true;
            }

            
        }

        return false;
    }


    



}