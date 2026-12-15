import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;  


public class Pong { // testing github

    public Pong () {
        objects.setObstacles();
    }


    // Instance Variables
    private int y, y2, ballX, ballY, realPY2, realPY, realBallX, realBallY;
    private int ballSpeedMultiplier = 2;
    Obstacle objects = new Obstacle(5);
    int xMovement = -4;
    int yMovement = -4;
    int bounces = 0;
    private int p1Score = 0, p2Score = 0;
    private int level = 0;
    private boolean wPressed = false;
    private boolean sPressed = false;
    private boolean upPressed = false;
    private boolean downPressed = false;

    // Method that draws the game, adding different elements for different levels
    public void drawGame(Graphics g) {
        // Always draw the background
        
        drawBackground(g);
        // Write instructions on start screen
        if (level == 0) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Press SPACE to Start", 250, 300);
            g.drawString("W/S Keys", 75, 300);
            g.drawString("UP/DOWN Keys", 550, 300);
        } 
        // Levels with gameplay need the ball and paddle
        else if (level == 1 || level == 3 || level == 5) {
            drawPaddle(g);
            drawBall(g);

            // Second and third game levels also need obstacles
            if (level >= 3) {
                objects.createObstacles(g);
            }
            // Final game level also needs faster movement
            if (level == 5) {
                ballSpeedMultiplier = 3;
            }
        } 
        // Pause screen between game levels
        if (level == 2 || level == 4) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Player 1 Score: " + p1Score, 75, 400);
            g.drawString("Player 2 Score: " + p2Score, 550, 400);
            g.drawString("Press SPACE to Start", 250, 300);
            g.setFont(new Font("Arial", Font.BOLD, 45));
            g.drawString("LEVEL " + level/2 + " COMPLETE", 150, 200);
        }
    
        // End Screen
        if (level >= 6) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Player 1 Score: " + p1Score, 75, 400);
            g.drawString("Player 2 Score: " + p2Score, 550, 400);
            g.setFont(new Font("Arial", Font.BOLD, 75));
            g.drawString("GAME OVER", 150, 300);

            // Print the winner
            g.setFont(new Font("Arial", Font.BOLD, 50));
            if (p1Score > p2Score) {
                g.drawString("Player 1 Wins!", 220, 500);
            } else if (p2Score > p1Score) {
                g.drawString("Player 2 Wins!", 220, 500);
            } else {
                g.drawString("TIE GAME!", 250, 500);
            }
        }
    }

    // Method that calls the methods which move the game
    public void startGame() {
        if (level == 1 || level == 3 || level == 5) {
            paddleMovement();
            ballMovement();
        }
    }
      
     // Method that allows the player paddles to move
    public void paddleMovement() {
        realPY = 50+y;
        realPY2 = 50+y2;    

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

    // Method that draws the players' paddles
    public void drawPaddle(Graphics g) {
        g.setColor(Color.WHITE);
        g.fillRect(50, 50+y, 15, 100); 
        g.fillRect(750, 50+y2, 15,100);    
    }

    // Method that draws the ball
    public void drawBall(Graphics g) {
        g.setColor(Color.WHITE);
        g.fillRect(400+ballX,300+ballY,25,25); 
        realBallX = 400+ballX;
        realBallY = 300+ballY;
    }

    // Method that draws the background
    public void drawBackground(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0,0,800,600);
    }

    // Method that consists of all of the ball movement logic
    public void ballMovement() {
        ballX += xMovement;
        ballY += yMovement;
        realBallX = 400 + ballX;
        realBallY = 300 + ballY;

        if (ballY <= -300) { //wall collisions
            yMovement = 2 * ballSpeedMultiplier;

        } else if (ballY >= 275) {
            yMovement = -2 * ballSpeedMultiplier; //top wall collision

        }

        if (xMovement < 0 && realBallX <= 65 && realBallX + 25 >= 50 && realBallY + 25 > realPY && realBallY < realPY + 100) {//p1 paddle collision

            xMovement = 2 * ballSpeedMultiplier;
        }



        if (xMovement > 0 && realBallX + 25 >= 750 && realBallX <= 765 && realBallY + 25 > realPY2 && realBallY < realPY2 + 100) { //p2 paddle collision

        xMovement = -2 * ballSpeedMultiplier;
        }

        if (realBallX <= 75 && realBallX >= 50) {
            // Ball hits top of paddle
            if (realBallY + 25 >= realPY && realBallY < realPY) {
                yMovement = -2 * ballSpeedMultiplier;
            }

            // Ball hits bottom of paddle
            if (realBallY <= realPY + 100 && realBallY + 25 > realPY + 100) {
                yMovement = 2 * ballSpeedMultiplier;
            }

        }

        if (realBallX >= 725 && realBallX <= 765) {
            // Ball hits top of paddle
            if (realBallY + 25 >= realPY2 && realBallY < realPY2) {
                yMovement = -2 * ballSpeedMultiplier;
            }

            // Ball hits bottom of paddle
            else if (realBallY <= realPY2 + 100 && realBallY + 25 > realPY2 + 100) {
                yMovement = 2 * ballSpeedMultiplier;
            }
        }
        
        /* Check if ball has left the screen
        if it has, award a point, move to next level,
        and reset the ball's position. 
        Ball went out on the right*/
        if (realBallX > 800) {
            p1Score++;
            level++;
            realBallX = 0;
            ballX = 0;
            ballY = 0;
            realBallY = 0;
            xMovement = 4;
            yMovement = 4;
        // Ball went out on the left
        } else if (realBallX < 0) {
            p2Score++;
            level++;
            realBallX = 0;
            ballX = 0;
            ballY = 0;
            realBallY = 0;
            xMovement = -4;
            yMovement = 4;
        }

        // if the level included the barriers, check for collisions with them
        if (level == 3 || level == 5) {

            if (objects.checkSideCollision(realBallX, realBallY, xMovement)) {
                xMovement = -xMovement;
            }

            if (objects.checkTopCollision(realBallX, realBallY, yMovement)) {
                yMovement = -yMovement;
            }
        }
    }

    /* Method that moves a paddle up
    Parameter tells the method which paddle to move */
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

    /* Method that moves a paddle down
    Parameter tells the method which paddle to move */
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

    /* Method that increases the level variable
    This moves the game on to the next screen
    (which could either be an instructions screen or game level) */
    public void levelIncrease(boolean ninePressed) {
        // If 9 was pressed, always increase the level
        if (ninePressed) {
            level++;
        } else {
            /* If space bar was pressed, only increase the level if 
            the current screen tells the used to press the space bar */
            if (level == 0 || level == 2 || level ==4) {
                level++;
            }
        }   
    }
}
