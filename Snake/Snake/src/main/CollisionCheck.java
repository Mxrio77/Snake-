 package main;

import java.util.Random;



import Entity.entity;

import apple.appleOBJ;
public class CollisionCheck extends entity {
 GamePanel gp;

  public  CollisionCheck(GamePanel gp) {
    this.gp = gp;
   
  }

  Random random = new Random();
    int[] appleX = {1,14};
     int[] appleY = {1,14};
     

    public int newRandomX = appleX[random.nextInt(appleX.length)];
    public int newRandomY = appleY[random.nextInt(appleY.length)]; 
  
  public void checkApple(entity Entity, appleOBJ Apple) {
    if(Entity.worldX == Apple.randomX * gp.tileSize && Entity.worldY == Apple.randomY * gp.tileSize) {
      gp.score += 100;
    
      Entity.collisionOn = true;
      Apple.randomizePosition();

      
    }
  }
}

  
