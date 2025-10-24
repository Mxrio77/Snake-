package main;

import java.awt.Font;
import java.awt.Graphics2D;

public class UI {
GamePanel gp;
  Font arial_30;
  Font arial_60;
  public boolean gameOver = false;
  public boolean youWin = false;

public UI(GamePanel gp) {
    this.gp = gp;
    
    arial_30 = new Font("Arial", Font.BOLD, 40);
    arial_60 = new Font("Arial", Font.BOLD, 60);

}

  

public void draw(Graphics2D g2) {
    String text = "GAME OVER";
    int x;
    int y;

    

    if(gameOver == true) {
     
     g2.setFont(arial_60);
     int textWidth = g2.getFontMetrics().stringWidth(text);
    x = (gp.screenWidth - textWidth) / 2;
    y = gp.screenHeight / 2;
     g2.drawString(text, x, y);

     g2.setFont(arial_30);
     text = "your score is " + gp.score;
     int textWidth1 = g2.getFontMetrics().stringWidth(text);
     x = (gp.screenWidth - textWidth1) / 2;
     y = (gp.screenHeight / 2) + (gp.tileSize * 2);
     g2.drawString(text, x, y);

     g2.setFont(arial_30);
     text = "Press SPACE to restart";
     int textWidth2 = g2.getFontMetrics().stringWidth(text);
     x = (gp.screenWidth - textWidth2) / 2;
     y = (gp.screenHeight / 2) + (gp.tileSize * 5);
     g2.drawString(text, x, y);
      
     
     

    } else if(gameOver != true) {
      text = "Score :" +gp.score;
    x = gp.tileSize/2;
    y = gp.tileSize;
    g2.setFont(arial_30);
    g2.drawString(text, x, y);
    }
    

    if(youWin) {

      text = "YOU WIN";
        g2.setFont(arial_60);
      int textWidth = g2.getFontMetrics().stringWidth(text);
      x = (gp.screenWidth - textWidth) / 2;
      y = gp.screenHeight / 2;
      g2.drawString(text, x, y);
    }
}
} 
