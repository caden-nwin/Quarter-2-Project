import java.awt.Graphics;
import java.awt.Color;
public class Obstacle {

    // Instance variables
    int y;
    Obstacle[] obs = new Obstacle[4];

    // Constructor
    public Obstacle(int y) {    
        this.y = y;
    }

    // Method or separate constructor to populate the array
    public void createObstacles(Graphics g) {

        for (Obstacle each : obs) {
            g.setColor(Color.WHITE);
            g.fillRect(375, each.y, 25, 40);
        }
    }

    public void setObstacles() {

        for (int i = 0; i < obs.length; i++) {
            obs[i] = new Obstacle(100 + 120 * i);
        }

    }

    public boolean checkSideCollision(int ballX, int ballY, int xMovement) {
        for (Obstacle each : obs) {

            if (ballY + 25 > each.y && ballY < each.y + 40) {
                /*if the ball is positive, and is on the left side then collision is detected*/
                //this is to c
                if ((xMovement > 0 && ballX < 375 && ballX + 25 >= 375)||(xMovement < 0 && ballX <= 400 && ballX + 25 > 400)) { 
                    return true;
                }
            }
        }
        return false;
    }

    public boolean checkTopCollision(int ballX, int ballY, int yMovement) {

    for (Obstacle each : obs) {

        if (ballX + 25 > 375 && ballX < 400) {

            if ((yMovement > 0 && ballY < each.y && ballY + 25 >= each.y) || (yMovement < 0 && ballY <= each.y + 40 && ballY + 25 > each.y + 40)) {
                return true;
            }
        }
    }
    return false;
    }
}