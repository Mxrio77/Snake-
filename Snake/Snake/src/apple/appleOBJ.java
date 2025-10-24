package apple;

import java.awt.Graphics2D;
import java.util.Random;

import javax.imageio.ImageIO;

import main.GamePanel;

public class appleOBJ {
    GamePanel gp;
    public Apple apple;
    public Random random = new Random();

     

     public int randomX;
     public int randomY;
    
    public appleOBJ(GamePanel gp) {
        this.gp = gp;
        getAppleImage();
        randomizePosition();
         
}   
        public void getAppleImage() {
            apple = new Apple();
            try {
                apple.image = ImageIO.read(getClass().getResourceAsStream("/res/apple/pomm1.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        }
        
        
            public void randomizePosition() {
            boolean valid = false;


            int tries = 0;

            while(!valid && tries < 1000) {
                randomX = random.nextInt(gp.maxCol);
                randomY = random.nextInt(gp.maxRow);  

                valid = true;

                if(gp.snake.bodyParts.size() > 0) {
                    for(Entity.Segment part : gp.snake.bodyParts) {
                        int segX = part.x / gp.tileSize;
                        int segY = part.y / gp.tileSize;
                        
                        if(segX == randomX && segY == randomY) {
                            valid = false;
                            break;
                        }
                    }
                }


                int headX = gp.snake.worldX / gp.tileSize;
                int headY = gp.snake.worldY / gp.tileSize;

                if(headX == randomX && headY == randomY) {
                    valid = false;
                }
                tries++;
            }



          
            }


    
    public void draw(Graphics2D g2) {
        g2.drawImage(apple.image, randomX * gp.tileSize, randomY * gp.tileSize, gp.tileSize, gp.tileSize, null);
    }
}
