package main;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;


import javax.swing.JPanel;

import Entity.SnakePlayer;
import apple.appleOBJ;
import tile.MapGame;

public class GamePanel extends JPanel implements Runnable  {

    // Declare les variables

    public int FPS;

    public final int originalTileSize = 16;
    public final int scale = 3;
    public final int tileSize = originalTileSize * scale;
    public  int screenWidth = tileSize * 15;
    public  int screenHeight = tileSize * 15;

    public int score;
    

    public int maxCol = screenWidth/tileSize;
    public int maxRow = screenHeight/tileSize;

    public UI ui = new UI(this);

    KeyHandler keyH = new KeyHandler();
    public CollisionCheck cCheck = new CollisionCheck(this);
    
    MapGame map = new MapGame(this);
    public SnakePlayer snake = new SnakePlayer(this, keyH);
    public appleOBJ apple = new appleOBJ(this);
    public Thread gameThread;
    
    

    public GamePanel() {
    this.setPreferredSize(new Dimension(screenWidth, screenHeight));
    this.setBackground(Color.BLACK);
    this.setFocusable(true);
    
   this.addKeyListener(keyH);
    
    
       
      
    }
    

     public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
        

        

         
      
    }


    public void run() {
            while(gameThread != null) {
                double drawInterval = 1000000000/FPS;
                double nextDrawTime = System.nanoTime() + drawInterval;

                update();

                repaint();

                double remainingTime = nextDrawTime - System.nanoTime();
                remainingTime /= 1000000;

                if(remainingTime<0) {
                    remainingTime = 0;
                }
                try {
                        Thread.sleep((long)remainingTime);

                        nextDrawTime+= drawInterval;
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }

            
    }
    

    public void update() {
        snake.update();       
              // Mouvement du snake 
              
    }


   
    

   

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;


        
        map.draw(g2);
        snake.draw(g2);
        apple.draw(g2);
        ui.draw(g2);
        g2.dispose();
    }
}
