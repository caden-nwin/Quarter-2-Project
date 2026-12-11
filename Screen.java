import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;


import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;


public class Screen extends JPanel implements KeyListener {

	// instance variables

        


	// Initialization Constructor
    private Pong pObj;
    




	public Screen() {
            pObj = new Pong();
             setFocusable(true);
             setLayout(null);
             
             


             // Set up KeyListening. requestFocusInWindow() directs focus to the current (this) JPanel
             this.requestFocusInWindow();
             this.addKeyListener(this);
	    
            // instantiate/initialize objects
            


	}

    //set the size of the JPanel container
	@Override
	public Dimension getPreferredSize(){
	    return new Dimension(800,600);
	}
	
    // Call the draw methods
	@Override
	public void paintComponent(Graphics g){
	    super.paintComponent(g);
        // Call the draw methods
        pObj.drawGame(g);
	}



    public void animate() {
        while (true) {
            try {
                Thread.sleep(10); //timer for animation
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
            

            if (pObj.getPlay()) { //if spacebar is clicked then play will start
                pObj.ballMovement();
                pObj.paddleMovement();
                 //updates shapes
            }
            repaint();
        }
        
   }

    @Override

    public void keyPressed(KeyEvent e){


		//interpret key clicks
		if (e.getKeyCode() == 38){   // up arrow
            pObj.player2Up(true);
		}
        if (e.getKeyCode() == 87){   // W pressed
            pObj.player1Up(true);
		}


		if (e.getKeyCode() == 40){   // down arrow
            pObj.player2Down(true);
		}
        if (e.getKeyCode() == 83){   // down arrow
            pObj.player1Down(true);
		}	

        if (e.getKeyCode() == 57) {    // 9 key
            pObj.levelIncrease(true);
        }

        if (e.getKeyCode() == 32) {    // space key
            pObj.levelIncrease(false);
        }
        
	}

    // Required KeyListener interface methods
    @Override public void keyTyped(KeyEvent e) {}

    @Override public void keyReleased(KeyEvent e) {


        if (e.getKeyCode() == 38){   // up arrow
            pObj.player2Up(false);
		}

        if (e.getKeyCode() == 87){   // w key
            pObj.player1Up(false);
		}


		//interpret key clicks
		if (e.getKeyCode() == 40){   // down arrow
            pObj.player2Down(false);
		}

        if (e.getKeyCode() == 83){   // s key
            pObj.player1Down(false);
		}




    }



    
	
}

