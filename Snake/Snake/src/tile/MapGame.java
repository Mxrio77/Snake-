package tile;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.imageio.ImageIO;

import main.GamePanel;


public class MapGame {
GamePanel gp;
public Tile[] tile;
public int mapTileNum[][];


public MapGame(GamePanel gp) {
    this.gp = gp;
    tile = new Tile[2];
    getTileImage();
    
    
    mapTileNum = new int[gp.screenWidth/gp.tileSize][gp.screenHeight/gp.tileSize];

    loadMap("/res/map/mapSnake.txt");
}

public void getTileImage() {

    try {
        tile[0] = new Tile();
        tile[0].image = ImageIO.read(getClass().getResourceAsStream("/res/tile/green1v2.png"));

        tile[1] = new Tile();
        tile[1].image = ImageIO.read(getClass().getResourceAsStream("/res/tile/green2v2.png"));

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    


public void loadMap(String filePath) {

    try {
    InputStream is = getClass().getResourceAsStream(filePath);
    BufferedReader br = new BufferedReader(new InputStreamReader(is));

    for (int row = 0; row < gp.maxRow; row++) {
        String line = br.readLine();
        if (line == null) break; // si le fichier est plus petit que prévu
        String[] numbers = line.split(" ");

        for (int col = 0; col < gp.maxCol; col++) {
            int num = Integer.parseInt(numbers[col]);
            mapTileNum[col][row] = num;
        }
    }


    br.close();
} catch (Exception e) {
    e.printStackTrace();
}
}

    public void draw(Graphics2D g2) {
        
            int x = 0;
            int y = 0;

            while(x < gp.maxCol && y < gp.maxRow) {
                int tileNum = mapTileNum[x][y];


                if(gp.maxCol>x) {
                g2.drawImage(tile[tileNum].image, x * gp.tileSize, y * gp.tileSize, gp.tileSize, gp.tileSize, null);
                
                }
                x++;

                if(x == gp.maxCol) {
                    x = 0;
                    y++;
                }
            }
        
            
    }
}
