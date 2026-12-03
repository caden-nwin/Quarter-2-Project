import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;


import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;


public class Screen extends JPanel implements KeyListener {

	// instance variables

    private boolean wPressed = false;
    private boolean sPressed = false;
    private boolean upPressed = false;
    private boolean downPressed = false;
    public int level = 0;
    
        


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



    public void animate() {
        
        while (true) {
            try {
                Thread.sleep(10);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
            
            if (level >= 1) {
            p.ballMovement();

            paddleMovement();
            
            repaint();
            }
        }
        
   }


        @Override


        public void keyPressed(KeyEvent e){


		//interpret key clicks
		if (e.getKeyCode() == 38){   // up arrow

            upPressed = true;

		}

        if (e.getKeyCode() == 87){   // up arrow

            wPressed = true;
		}


		//interpret key clicks
		if (e.getKeyCode() == 40){   // down arrow

            downPressed = true;
		}

        if (e.getKeyCode() == 83){   // down arrow

            sPressed = true;
		}



		
	}
    


    // Required KeyListener interface methods
    @Override public void keyTyped(KeyEvent e) {}


    @Override public void keyReleased(KeyEvent e) {


        if (e.getKeyCode() == 38){   // up arrow

            upPressed = false;
		}

        if (e.getKeyCode() == 87){   // up arrow

            wPressed = false;
		}


		//interpret key clicks
		if (e.getKeyCode() == 40){   // down arrow

            downPressed = false;
		}

        if (e.getKeyCode() == 83){   // down arrow

            sPressed = false;
		}

        if (e.getKeyCode() == 32) {
            level = 1;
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



    
	
}

