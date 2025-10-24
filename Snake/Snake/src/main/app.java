package main;


import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;





import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;


import snakeConfig.Snake;

public class app implements ActionListener {

    
    public static boolean startPressed = false;
   public static JButton bStart, bSlow, bNormal, bFast;
   public static JFrame frame, frame1;
    public static JLabel title, chooseSpeed;
 

   public static Snake snake;

  public static GamePanel gp = new GamePanel();
    

    
 public static void main(String[] args) {

    
    app monApp = new app();
    
    frame1 = new JFrame();

   

    
    

    bStart = new JButton("Play");
    bStart.setForeground(new Color(137, 239, 0));
    bStart.setBackground(Color.BLACK);
    bStart.setBounds(310,550,100,50);
    bStart.setBorderPainted(false);
    bStart.setFocusPainted(false);
    bStart.setEnabled(false);


    bSlow = new JButton("Slow");
    bSlow.setForeground(new Color(137, 239, 0));
    bSlow.setBackground(Color.BLACK);
    bSlow.setBounds(200,370,100,50);
    bSlow.setBorderPainted(false);
    bSlow.setFocusPainted(false);

    bNormal = new JButton("Normal");
    bNormal.setForeground(new Color(137, 239, 0));
    bNormal.setBackground(Color.BLACK);
    bNormal.setBounds(310,370,100,50);
    bNormal.setBorderPainted(false);
    bNormal.setFocusPainted(false);

    bFast = new JButton("Fast");
    bFast.setForeground(new Color(137, 239, 0));
    bFast.setBackground(Color.BLACK);
    bFast.setBounds(420,370,100,50);
    bFast.setBorderPainted(false);
    bFast.setFocusPainted(false);

   
        Font snakeFont = new Font("Press Start 2P", Font.PLAIN, 60);
         title = new JLabel("SNAKE");
        title.setBounds(260,50,250,100);
        title.setFont(snakeFont);
        title.setForeground(Color.BLACK); 
        frame1.add(title);

        Font snakeFont1 = new Font("Press Start 2P", Font.PLAIN, 24);
        chooseSpeed = new JLabel("Select the speed");
        chooseSpeed.setHorizontalAlignment(JLabel.CENTER);
        chooseSpeed.setBackground(Color.BLACK);
        chooseSpeed.setOpaque(true); 
        chooseSpeed.setBounds(235,270,250,50);
        chooseSpeed.setFont(snakeFont1);
        chooseSpeed.setForeground(new Color(137, 239, 0));
        frame1.add(chooseSpeed);

        
  
    
    
    bStart.addActionListener(monApp);   bSlow.addActionListener(monApp); bNormal.addActionListener(monApp); bFast.addActionListener(monApp);

    frame1.add(bStart); frame1.add(bSlow); frame1.add(bNormal); frame1.add(bFast);




    frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    
    frame1.setTitle("MENU SNAKE");


        frame1.setSize(720, 720);
    frame1.getContentPane().setBackground(new Color(137, 239, 0));
    frame1.setFocusable(true);
        
    frame1.setLayout(null);
    frame1.setLocationRelativeTo(null);
    frame1.setVisible(true);
    

    





    

    }


 

 @Override
 public void actionPerformed(ActionEvent e) {
    

    if(e.getSource() == bStart) {
        startPressed = true;
        frame1.dispose();
    }

    if(startPressed == true) {
        
    JFrame frame = new JFrame();
 
    
    

    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setResizable(false);

    
    frame.setTitle("Snake");

    frame.add(gp);
    gp.startGameThread();
    frame.pack();
    frame.setVisible(true);
    frame.setLocationRelativeTo(null);
    
    
}


    

     if(e.getSource() == bSlow) {
       gp.FPS = 50;

       bSlow.setEnabled(false);
       bNormal.setEnabled(true);
       bFast.setEnabled(true);

       bStart.setEnabled(true);
    }
    if(e.getSource() == bNormal) {
        gp.FPS = 70;

       bSlow.setEnabled(true);
       bNormal.setEnabled(false);
       bFast.setEnabled(true);
       
       bStart.setEnabled(true);
    }

    if(e.getSource() == bFast) {
        gp.FPS = 100;

       bSlow.setEnabled(true);
       bNormal.setEnabled(true);
       bFast.setEnabled(false);

       bStart.setEnabled(true);
    } 

    

    

 }




  
}

