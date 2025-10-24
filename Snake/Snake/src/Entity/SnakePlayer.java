package Entity;

import java.awt.Graphics2D;
import java.util.ArrayList;

import javax.imageio.ImageIO;


import main.GamePanel;
import main.KeyHandler;
import main.SoundEffect;
import main.UI;
import snakeConfig.Snake;


public class SnakePlayer extends entity {
GamePanel gp;
KeyHandler keyH;

public Snake snakeUp, snakeDown, snakeLeft, snakeRight;
int moveCounter = 0;
int moveInterval = 8;

public boolean soundPlayed = false;


public int oldX;
public int oldY;

public ArrayList<Entity.Segment> bodyParts = new ArrayList<>();

UI ui;
Snake snake = new Snake();
Snake snakeBody = new Snake(); // création du corps 
SoundEffect sound = new SoundEffect();



public SnakePlayer(GamePanel gp, KeyHandler keyH) {

    
this.gp = gp;
this.keyH = keyH;
this.ui = gp.ui;
snakeImage();
setDefaultValue();



}

public void snakeImage(){
    
        try {
             snakeUp = new Snake();
            snakeUp.image = ImageIO.read(getClass().getResourceAsStream("/res/snake/snakeUp.png"));
            
            snakeDown = new Snake();
            snakeDown.image = ImageIO.read(getClass().getResourceAsStream("/res/snake/snakeDown.png"));

            snakeLeft = new Snake();
            snakeLeft.image = ImageIO.read(getClass().getResourceAsStream("/res/snake/snakeLeft.png"));

            snakeRight = new Snake();
            snakeRight.image = ImageIO.read(getClass().getResourceAsStream("/res/snake/snakeR.png"));

            snakeBody = new Snake();
            snakeBody.image = ImageIO.read(getClass().getResourceAsStream("/res/snake/snakeBody.png"));


            


        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

     public void setDefaultValue() {
      worldX = gp.tileSize * 7;
      worldY = gp.tileSize * 7;
      direction = "right";
      speed = gp.tileSize;
      nextDirection = "right";
      
      
    } 

     public void update() {

        if(ui.gameOver) {
                    speed = 0;
                }


                if(ui.gameOver) {
                        speed = 0;
                if(keyH.spacePressed ) {
            
                    ui.gameOver = false;
            speed = gp.tileSize;        
            nextDirection = "right";        
            worldX = gp.tileSize * 7;
            worldY = gp.tileSize * 7;
            direction = "right";
            gp.score = 0;
            soundPlayed = false;
            
            bodyParts.clear();
            
            keyH.spacePressed = false;
                
                }
            
        }

        if(ui.gameOver == true && soundPlayed == false) {
            SoundEffectBonk();
            soundPlayed= true;
        }
 
       
                

        if(keyH.upPressed == true || keyH.downPressed == true || keyH.leftPressed == true || keyH.rightPressed == true ){
            if(keyH.upPressed && direction != "down") {
                nextDirection = "up";
            } else if(keyH.downPressed && direction != "up") {
                 nextDirection = "down";
             } else if(keyH.leftPressed && direction != "right") {
                 nextDirection = "left";
             } else if(keyH.rightPressed && direction != "left") {
                 nextDirection = "right";
             }
            
        }
                moveCounter++;


                oldX = worldX;
                oldY = worldY;      
                
                if(moveCounter>= moveInterval) {

                    direction = nextDirection;

                 switch(direction) {
                    case "up"    : worldY -= speed; snake.image = snakeUp.image;  break;
                    case "down"  : worldY += speed; snake.image = snakeDown.image; break;
                    case "left"  : worldX -= speed; snake.image = snakeLeft.image; break;
                    case "right" : worldX += speed; snake.image = snakeRight.image; break;
                 }  
                 moveBody();
                 moveCounter = 0;
                }
                
                collisionOn = false;
                gp.cCheck.checkApple(this,gp.apple);
                cCheckSnake();
               
               
                if(collisionOn) {
                    grow();
                    collisionOn = false;
                    SoundEffectApple();
                    
                }
                


                
                if(gp.score >= 15*15*100) {
                    ui.youWin = true;
                    return;
                }
                checkMaxScreen();
                
                 
            }

             public void checkMaxScreen() {
             if(worldX > gp.screenWidth - gp.tileSize || worldY > gp.screenHeight - gp.tileSize || worldX < 0 || worldY < 0) {
              ui.gameOver = true;
             
             }

             } 


              public void SoundEffectApple() {
                sound.setFile(0);
                sound.play();

             }

             public void SoundEffectBonk() {
                sound.setFile(1);
                sound.play();
                
                
 
             }

              /* public void wallHack() {
                if(worldX >= gp.screenWidth) {
                    worldX -= gp.tileSize * 15;
                }
                else if(worldX < 0) {
                    worldX += gp.tileSize * 15;
                }
                 else if(worldY >= gp.screenHeight) {
                    worldY -= gp.tileSize * 15;
                } else if(worldY < 0) {
                    worldY += gp.tileSize * 15;
                }
             } */

            
                
            public void grow() {
                 
                bodyParts.add(new Entity.Segment(oldX, oldY));
                
            }
        
            public void moveBody() {

                for(int i = bodyParts.size() - 1; i > 0; i--) {
                    bodyParts.get(i).x = bodyParts.get(i - 1).x;
                    bodyParts.get(i).y = bodyParts.get(i - 1).y;
                    
                 }

                 if(bodyParts.size() > 0) {
                    bodyParts.get(0).x = oldX;
                    bodyParts.get(0).y = oldY;

                 }
            }

            public void cCheckSnake()  {
                for(Segment part : bodyParts) {
                    if (worldX == part.x && worldY == part.y) {
                        ui.gameOver = true;
                    }
                }
                
            }
     
    

    public void draw(Graphics2D g2) {
        g2.drawImage(snake.image, worldX, worldY, gp.tileSize, gp.tileSize, null);

        
        for(Segment part : bodyParts) {
            g2.drawImage(snakeBody.image, part.x, part.y, gp.tileSize, gp.tileSize, null);
        }
    }
}
