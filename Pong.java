import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;  


public class Pong { // testing github


       // Instance Variables


    private int y, y2, ballX, ballY, realPY2, realPY, realCX, realCY;
    private int ballSpeedMultiplier = 1;
    Obstacle objects = new Obstacle(5);

    int xMovement = -4;
    int yMovement = -4;
    int bounces = 0;
    private int level = 0;
    private boolean wPressed = false;
    private boolean sPressed = false;
    private boolean upPressed = false;
    private boolean downPressed = false;

    




      // Constructor
      
      public void drawGame(Graphics g) {
        // Start screen
        if (level == 0) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Press SPACE to Start", 250, 300);
        g.drawString("W/S Keys", 75, 300);
        g.drawString("UP/DOWN Keys", 550, 300);

        } 
        // Levels other than the start screen need paddle and ball
        else {
            drawPaddle(g);
            drawBall(g);
        } 
        // Levels 2 and beyond need obstacles
        if (level >= 2) {


            objects.createObstacles(g);


        }
        // Level 3 also has faster ball speed
        if (level == 3) {
            ballSpeedMultiplier = 2;
        }


    
      }
      


      // Example: Draw a score table. 

      public void paddleMovement() {

        if (wPressed) {
        moveUp(1);
        }

        if (sPressed) {
        moveDown(1);
        }

        if (upPressed) {
        moveUp(2);
        }

        if (downPressed) {
        moveDown(2);
        }
}
      

      /* Draw the machine (this can be just a box or you can import an image) with the 3 numbers, current balance, 
         and calls drawPayOut() */
    public void drawPaddle(Graphics g) {
        g.setColor(Color.WHITE);
        g.fillRect(50, 50+y, 15, 100);
        g.fillRect(750, 50+y2, 15,100);

        realPY = 50+y;
        realPY2 = 50+y2;
        
    }

    public boolean getPlay() {
        if (level > 0) {
            return true;
        } else {
            return false;
        }
    }

   

    public void drawBall(Graphics g) {
        g.setColor(Color.WHITE);
        g.fillRect(400+ballX,300+ballY,25,25);

        realCX = 400+ballX;
        realCY = 300+ballY;
        
    }

    /*  realPY = 50+y;
        realPY2 = 50+y2;
        */
    public void drawBackground(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0,0,800,600);
    }

    public void ballMovement() {
        
        ballX += xMovement;
        ballY += yMovement;

        if (ballY <= -300) {

        yMovement = 4 * ballSpeedMultiplier;

        } else if (ballY >= 250) {

        yMovement = -4 * ballSpeedMultiplier;

        }

        if (realCX >= 0 && realCX <= 800) {

            if (realCX <= 75 && realCY > realPY-60 && realCY < realPY+60) {
            xMovement = 4 * ballSpeedMultiplier;

            bounces += 1;

        } else if (realCX >= 725 && realCY > realPY2-60 && realCY < realPY2+60) {
            xMovement = -4; //testing -u

            bounces+=1;
        }

        if (realCX <= 75 && realCX >= 50) {

            if (realCY <= realPY && realCY+25 >= realPY) {

            yMovement = -4 * ballSpeedMultiplier;

            } else if (realCY+25 >= realPY+100 && realCY <= realPY+100) {

            yMovement = 4 * ballSpeedMultiplier;

            }
        }


        if (realCX >= 725 && realCX <= 765) {


            if (realCY <= realPY2 && realCY+25 >= realPY2) {

            yMovement = -4;

            } else if (realCY+25 >= realPY2+100 && realCY <= realPY2+100) {

            yMovement = 4;

            }

}
        }
        
    }


    public void moveUp(int i) {
        if (i == 1) {
            if (y > -50) {
                y-=8;
		}
        } else if (i == 2) { //differentiates movement between the respective paddles
            if (y2 > -50) {
                y2-=8;
		}
        }
	}

    public void moveDown(int j) {
        if (j == 1) {
            if(y+150 < 600) {
		        y+=8;
		}
        } else if (j  ==2) {
            if(y2+150 < 600) {
		        y2+=8;
		}

        }
		
	}

    public int getBounces() {

        return bounces;

    }

    public void player1Up(boolean pressed) {
    wPressed = pressed;
    }

    public void player1Down(boolean pressed) {
    sPressed = pressed;
    }

    public void player2Up(boolean pressed) {
    upPressed = pressed;
    }

    public void player2Down(boolean pressed) {
    downPressed = pressed;
    }

    public void levelIncrease(boolean ninePressed) {
        if (ninePressed) {
            level++;
        } else {
            if (level == 0) {
                level++;
            }
        }   
    }
     

}
