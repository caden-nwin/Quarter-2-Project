import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;  


public class Pong { // testing github


       // Instance Variables
    int y, y2, ballX, ballY, realPY2, realPY, realCX, realCY;

    int xMovement = -4;
    int yMovement = -4;
    public int bounces = 0;
    int ballVelocity = 6;



      // Constructor
      public Pong() {
        //Example: Initialize/instantiate instance variables

      }


      // Example: Draw a score table. 

      public void drawScore() {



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

        yMovement = ballVelocity;

        } else if (ballY >= 275) {

        yMovement = -ballVelocity;

        }

        if (realCX >= 0 && realCX <= 800) {

            if (realCX <= 75 && realCY > realPY-60 && realCY < realPY+60) {
            xMovement = ballVelocity;

            bounces += 1;


=======
        } else if (realCX >= 725 && realCY > realPY2-60 && realCY < realPY2+60) {
            xMovement = -ballVelocity; //testing -u
>>>>>>> 3115c39c7b6f9f41f50562694f850b5fbaa9bddb

                bounces+=1;
            }
        }

        if (realCX <= 75 && realCX >= 50) {

            if (realCY <= realPY && realCY+25 >= realPY) {

            yMovement = -ballVelocity;

            } else if (realCY+25 >= realPY+100 && realCY <= realPY+100) {

            yMovement = ballVelocity;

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

    public void paddleMovement() {
        if (wPressed) {
            p.moveUp(1);
        } else if (sPressed) {
            p.moveDown(1);
        }
        if (upPressed) {
            p.moveUp(2);
        } else if (downPressed) {
            p.moveDown(2);
        }

    

    }

    public void moveUp(int i) {
        if (i == 1) {
            if (y > -50) {
                y-=5;
		}
        } else if (i == 2) { //differentiates movement between the respective paddles
            if (y2 > -50) {
                y2-=5;
		}
        }
	}

    public void moveDown(int j) {
        if (j == 1) {
            if(y+150 < 600) {
		   y+=5;
		}
        } else if (j  ==2) {
            if(y2+150 < 600) {
		   y2+=5;
		}

        }
		
	}

    public int getBounces() {

        return bounces;

    }

    if (level == 0) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Press SPACE to Start", 250, 300);
        g.drawString("W/S Keys", 75, 300);
        g.drawString("UP/DOWN Keys", 550, 300);

    }   else if (level >= 1) {
        p.drawPaddle(g);
        p.drawBall(g);

    } 



 

}
