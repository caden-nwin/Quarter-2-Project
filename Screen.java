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
    Pong p = new Pong();
    private int bounceCount = p.getBounces();


	public Screen() {
             setFocusable(true);
             setLayout(null);


             // Set up KeyListening. requestFocusInWindow() directs focus to the current (this) JPanel
             this.requestFocusInWindow();
             this.addKeyListener(this);
	    
            // instantiate/initialize objects
            
	}

    
//testing git add -u

    //set the size of the JPanel container
	@Override
	public Dimension getPreferredSize(){
	    return new Dimension(800,600);
	}
	
    // Call the draw methods
	@Override
	public void paintComponent(Graphics g){
	    super.paintComponent(g);
        p.drawBackground(g);
        // Call the draw methods

        p.drawGame(g);
        
       


	}



    public void animate() {

        
        
        while (true) {
            try {
                Thread.sleep(10); //timer for animation
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
            

            if (p.getPlay()) { //if spacebar is clicked then play will start
                p.ballMovement();
                p.paddleMovement();
                repaint(); //updates shapes
            }
        }
        
   }


        @Override


        public void keyPressed(KeyEvent e){

		//interpret when key is pressed
		if (e.getKeyCode() == 38){   // up arrow
            p.player2Up(true);
		}
        if (e.getKeyCode() == 87){   // W pressed
            p.player1Up(true);
		}
		//interpret key clicks
		if (e.getKeyCode() == 40){   // down arrow
            p.player2Down(true);
		}
        if (e.getKeyCode() == 83){   // down arrow
            p.player1Down(true);
		}	
	}

    // Required KeyListener interface methods
    @Override public void keyTyped(KeyEvent e) {}


    @Override public void keyReleased(KeyEvent e) {


        if (e.getKeyCode() == 38){   // up arrow
            p.player2Up(false);
		}

        if (e.getKeyCode() == 87){   // w key
            p.player1Up(false);
		}


		//interpret key clicks
		if (e.getKeyCode() == 40){   // down arrow
            p.player2Down(false);
		}

        if (e.getKeyCode() == 83){   // s key
            p.player1Down(false);
		}

        if (e.getKeyCode() == 57) {    // 9 key
            p.levelIncrease(true);
        }

        if (e.getKeyCode() == 32) {    // space key
            p.levelIncrease(false);
            repaint();

        }



    }



    
	
}

