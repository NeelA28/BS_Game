package code;

/**
 * Class ArcadeDemo
 * This class contains demos of many of the things you might
 * want to use to make an animated arcade game.
 * 
 * Adapted from the AppletAE demo from years past. 
 */

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.MouseEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import javax.sound.sampled.Clip;

import java.awt.Font;
import java.awt.Color;

public class Neel extends AnimationPanel 
{

    //Constants
    //-------------------------------------------------------

    //Instance Variables
    //-------------------------------------------------------
   
    boolean wPressed = false;
    boolean aPressed = false;
    boolean sPressed = false;
    boolean dPressed = false;
    boolean qPressed = false;
    boolean ePressed = false;
    boolean iPressed = false;
    boolean jPressed = false;
    boolean kPressed = false;
    boolean lPressed = false;
    boolean uPressed = false;
    boolean oPressed = false;
    boolean canShoot = true;
    boolean canShoot2 = true;
    boolean showStart = true;
    boolean endGame = false;
    int counter1 = 0;
    int counter2 = 0;
    int frameNum;
    int frameNum2;
    int frameNum3;
    int frameNum4;
    int level = 0;
    int round = 1;
    Font font1 = new Font("SansSerif",Font.BOLD , 36);
    Font font0;
    Image img;
    Image img2;
    Image start;
    Image back;
    Image storm;
    Image end;
    Piper player1 = new Piper(0);
    Piper player2 = new Piper(screenSize.width);
    Aim aimer = new Aim(0);
    Aim aimer2 = new Aim(Math.PI);
    ArrayList<Projectile> bullets = new ArrayList<Projectile>();
    static Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();


    //Constructor
    //-------------------------------------------------------
    public Neel()
    {   //Enter the name and width and height.  
        super("ArcadeDemo", screenSize.width, screenSize.height);
    }
       
    //The renderFrame method is the one which is called each time a frame is drawn.
    //-------------------------------------------------------
    protected void renderFrame(Graphics g) 
    {
        font0 = g.getFont();
        if((endGame && counter1==2)|| counter1 == 2)//makes endscreen
        {
            g.setFont(font1);
            g.drawImage(end, 0, 0, this);                 
            g.drawString("Player 2 wins!", 850, 300 );
        }
        else if((endGame && counter2==2) || counter2 == 2)//makes endscreen
        {
            g.setFont(font1);
            g.drawImage(end, 0, 0, this);
            g.drawString("Player 1 wins!", 850, 300);
        }
        else if(showStart)//makes startscreen
        {
            g.setFont(font1);
            g.drawImage(start, 0, 0, this);
            g.drawString("CLICK TO PLAY", 540, 720);
        }
        else{
            if(player1.getHealth()<=0||player2.getHealth()<=0)//resets round
            {
                if(player1.getHealth()<=0)
                    counter1++;
                else if(player2.getHealth()<=0)
                    counter2++;
                initRound();
                
                round++;
                
            }
            if(round == 4)
                    endGame = true;
            g.drawImage(back, 0, 0, this);
            g.fillRect(10, 10, player1.getHealth()/2, 30);
            g.fillRect(855+(500-player2.getHealth()/2),10,player2.getHealth()/2,30);
            g.setFont(font1);
            g.drawString("Player 1",10,75);
            g.drawString("Player 2", 1215, 75);
            g.setColor(Color.WHITE);
            g.drawString(player1.getHealth()+"",15,38);
            g.drawString(player2.getHealth()+"", 1275,38);
            g.setColor(Color.BLACK);
            g.drawString("Round "+round, 600, 40);
            //codes the game
            //draw players
            img = player1.getImage();
            img2 = player2.getImage();
            g.drawImage(img,player1.getX(), player1.getY(), this);
            g.drawImage(img2, player2.getX(), player2.getY(), this);
            //movement for players
            if(wPressed){
                player1.moveUp();
                if(player1.intersecta(245, 135, 400, 193))
                    player1.moveDown();
                if(player1.intersecta(317, 193, 400, 253))
                    player1.moveDown();
                if(player1.intersecta(791, 77, 869, 200))
                    player1.moveDown();
                if(player1.intersecta(463, 520, 548, 660))
                    player1.moveDown();
                if(player1.intersecta(965, 450, 1050, 590))
                    player1.moveDown();
                if(player1.intersecta(1050, 517, 1136, 589))
                    player1.moveDown();
            }
            if(aPressed){
                player1.moveLeft();
                if(player1.intersectl(245, 135, 400, 193))
                    player1.moveRight();
                if(player1.intersectl(317, 193, 400, 253))
                    player1.moveRight();
                if(player1.intersectl(791, 77, 869, 200))
                    player1.moveRight();
                if(player1.intersectl(463, 520, 548, 660))
                    player1.moveRight();
                if(player1.intersectl(965, 450, 1050, 590))
                    player1.moveRight();
                if(player1.intersectl(1050, 517, 1136, 589))
                    player1.moveRight();
            }
            if(sPressed){
                player1.moveDown();
                if(player1.intersectb(245, 135, 400, 193))
                    player1.moveUp();
                if(player1.intersectb(317, 193, 400, 253))
                    player1.moveUp();
                if(player1.intersectb(791, 77, 869, 200))
                    player1.moveUp();
                if(player1.intersectb(463, 520, 548, 660))
                    player1.moveUp();
                if(player1.intersectb(965, 450, 1050, 590))
                    player1.moveUp();
                if(player1.intersectb(1050, 517, 1136, 589))
                    player1.moveUp();
            }
            if(dPressed){
                player1.moveRight();
                if(player1.intersectr(245, 135, 400, 193))
                    player1.moveLeft();
                if(player1.intersectr(317, 193, 400, 253))
                    player1.moveLeft();
                if(player1.intersectr(791, 77, 869, 200))
                    player1.moveLeft();
                if(player1.intersectr(463, 520, 548, 660))
                    player1.moveLeft();
                if(player1.intersectr(965, 450, 1050, 590))
                    player1.moveLeft();
                if(player1.intersectr(1050, 517, 1136, 589))
                    player1.moveLeft();
            }
            if(iPressed){
                player2.moveUp();
                if(player2.intersecta(245, 135, 400, 193))
                    player2.moveDown();
                if(player2.intersecta(317, 193, 400, 253))
                    player2.moveDown();
                if(player2.intersecta(791, 77, 869, 200))
                    player2.moveDown();
                if(player2.intersecta(463, 520, 548, 660))
                    player2.moveDown();
                if(player2.intersecta(965, 450, 1050, 590))
                    player2.moveDown();
                if(player2.intersecta(1050, 517, 1136, 589))
                    player2.moveDown();
            }
            if(jPressed){
                player2.moveLeft();
                if(player2.intersectl(245, 135, 400, 193))
                    player2.moveRight();
                if(player2.intersectl(317, 193, 400, 253))
                    player2.moveRight();
                if(player2.intersectl(791, 77, 869, 200))
                    player2.moveRight();
                if(player2.intersectl(463, 520, 548, 660))
                    player2.moveRight();
                if(player2.intersectl(965, 450, 1050, 590))
                    player2.moveRight();
                if(player2.intersectl(1050, 517, 1136, 589))
                    player2.moveRight();
            }
            if(kPressed){
                player2.moveDown();
                if(player2.intersectb(245, 135, 400, 193))
                    player2.moveUp();
                if(player2.intersectb(317, 193, 400, 253))
                    player2.moveUp();
                if(player2.intersectb(791, 77, 869, 200))
                    player2.moveUp();
                if(player2.intersectb(463, 520, 548, 660))
                    player2.moveUp();
                if(player2.intersectb(965, 450, 1050, 590))
                    player2.moveUp();
                if(player2.intersectb(1050, 517, 1136, 589))
                    player2.moveUp();
            }
            if(lPressed){
                player2.moveRight();
                if(player2.intersectr(245, 135, 400, 193))
                    player2.moveLeft();
                if(player2.intersectr(317, 193, 400, 253))
                    player2.moveLeft();
                if(player2.intersectr(791, 77, 869, 200))
                    player2.moveLeft();
                if(player2.intersectr(463, 520, 548, 660))
                    player2.moveLeft();
                if(player2.intersectr(965, 450, 1050, 590))
                    player2.moveLeft();
                if(player2.intersectr(1050, 517, 1136, 589))
                    player2.moveLeft();
            }
            //draws the aimer
            g.fillOval(aimer.getCos() + player1.getX() + 20,aimer.getSin() + player1.getY() + 25, 10, 10);
            if(qPressed)
                aimer.cw();
            if(ePressed)
                aimer.countercw();
            g.fillOval(aimer2.getCos() + player2.getX() + 20,aimer2.getSin() + player2.getY() + 25, 10, 10);
            if(uPressed)
                aimer2.cw();
            if(oPressed)
                aimer2.countercw();
            //makes projectiles and chekcs if anything intersects them
            for(Projectile p : bullets)
            {
                if(p.intersect(player1.getX(), player1.getY(), player1.getX()+player1.getpw(), player1.getY() + player1.getph()) && p.getPlayer() == 2)
                {
                    p.setFrozen(true);
                    player1.changeHealth(200);
                }
                if(p.intersect(player2.getX(), player2.getY(),player2.getX()+player2.getpw(),player2.getY()+player2.getph()) && p.getPlayer() == 1)
                {
                    p.setFrozen(true);
                    player2.changeHealth(200);
                }
                if(p.intersect(245, 135, 400, 193))
                    p.setFrozen(true);
                if(p.intersect(317, 193, 400, 253))
                    p.setFrozen(true);
                if(p.intersect(791, 77, 869, 200))
                    p.setFrozen(true);
                if(p.intersect(463, 520, 548, 660))
                    p.setFrozen(true);
                if(p.intersect(965, 450, 1050, 590))
                    p.setFrozen(true);
                if(p.intersect(1050, 517, 1136, 589))
                    p.setFrozen(true);
            }
            for(int i = bullets.size() - 1; i >= 0; i--)
            {
                Projectile p = bullets.get(i);
                g.fillRect(p.getX(), p.getY(), player1.getbw(),player1.getbh());
                p.animate();
                if(Math.sqrt((p.getX()-p.getsx())*(p.getX()-p.getsx())+(p.getY()-p.getsy())*(p.getY()-p.getsy())) > player1.getRange()){
                    p.setFrozen(true);          
                }
                if(p.isFrozen())
                    bullets.remove(i);        
            }
            if(frameNumber == frameNum + 50)
                    canShoot = true;
            if(frameNumber == frameNum2 + 50)
                    canShoot2 = true;
            //makes storm clouds
            if((frameNumber)%500 == 0)
            {
                level++;
            }
            for(int i = 1; i <= level; i++)
            {
                for(int j = -37; j<=767; j+=70)
                {
                    g.drawImage(storm, -18 + (i - 1)*70, j, this);
                    g.drawImage(storm,1382 - i*70,j,this);
                }
                if(level >= 5)
                {
                    for(int k = -18; k<=1365; k+=70)
                    {
                        g.drawImage(storm, k, -37+(i-5)*70, this);
                        g.drawImage(storm, k, 803-(i-4)*70, this);
                    }
                }
            }
            if(player1.getX()<-18+(level)*70 || player1.getX()+player1.getpw()>1382 - (level)*70 || player1.getY()<-37+(level - 4)*70 || player1.getY()+player1.getph()>803- (level-4)*70)
                player1.changeHealth(2);
            if(player2.getX()<-18+(level)*70 || player2.getX()+player2.getpw()>1382 - (level)*70 || player2.getY()<-37+(level - 4)*70 || player2.getY()+player2.getph()>803- (level-4)*70)
                player2.changeHealth(2);

        }    
        
    }//--end of renderFrame method--
    
    public void initRound()//resets round
    {
    canShoot = true;
    canShoot2 = true;
    frameNum = 0;
    frameNum2 = 0;
    frameNum3 = 0;
    frameNum4 = 0;
    frameNumber = 0;
    level = -1;
    player1 = new Piper(0);
    player2 = new Piper(screenSize.width);
    aimer = new Aim(0);
    aimer2 = new Aim(Math.PI);
    bullets = new ArrayList<Projectile>();
    }
    //-------------------------------------------------------
    //Respond to Mouse Events
    //-------------------------------------------------------
    public void mouseClicked(MouseEvent e)  
    { 
       if(showStart){
           showStart = false;
           frameNumber = 0;
       }
    }
    
    //-------------------------------------------------------
    //Respond to Keyboard Events
    //-------------------------------------------------------
    public void keyTyped(KeyEvent e) 
    {
        char c = e.getKeyChar();        
        
        if((c=='r' || c=='R')&& canShoot == true)
        {    
            canShoot = false;
            frameNum = frameNumber;
            player1.shoot(bullets,aimer.getCos() + player1.getX() + 20,aimer.getSin() + player1.getY() + 25,1);
        }
        if((c=='p' || c=='P')&& canShoot2 == true)
        {    
            canShoot2 = false;
            frameNum2 = frameNumber;
            player2.shoot(bullets,aimer2.getCos() + player2.getX() + 20,aimer2.getSin() + player2.getY() + 25,2);
        }
    }
    
    public void keyPressed(KeyEvent e)
    {
        int v = e.getKeyCode();
        
        if(v == KeyEvent.VK_ESCAPE) {
            System.exit(0);
        }
        if(v == KeyEvent.VK_W)
            wPressed = true;
        if(v == KeyEvent.VK_A)
            aPressed = true;
        if(v == KeyEvent.VK_S)
            sPressed = true;
        if(v == KeyEvent.VK_D)
            dPressed = true;
        if(v == KeyEvent.VK_Q)
            qPressed = true;
        if(v == KeyEvent.VK_E)
            ePressed = true;
        if(v == KeyEvent.VK_I)
            iPressed = true;
        if(v == KeyEvent.VK_J)
            jPressed = true;
        if(v == KeyEvent.VK_K)
            kPressed = true;
        if(v == KeyEvent.VK_L)
            lPressed = true;
        if(v == KeyEvent.VK_U)
            uPressed = true;
        if(v == KeyEvent.VK_O)
            oPressed = true;
    }

    public void keyReleased(KeyEvent e)
    {
        int v = e.getKeyCode();
        
        if(v == KeyEvent.VK_W)
            wPressed = false;
        if(v == KeyEvent.VK_A)
            aPressed = false;
        if(v == KeyEvent.VK_S)
            sPressed = false;
        if(v == KeyEvent.VK_D)
            dPressed = false;
        if(v == KeyEvent.VK_Q)
            qPressed = false;
        if(v == KeyEvent.VK_E)
            ePressed = false;
        if(v == KeyEvent.VK_I)
            iPressed = false;
        if(v == KeyEvent.VK_J)
            jPressed = false;
        if(v == KeyEvent.VK_K)
            kPressed = false;
        if(v == KeyEvent.VK_L)
            lPressed = false;
        if(v == KeyEvent.VK_U)
            uPressed = false;
        if(v == KeyEvent.VK_O)
            oPressed = false;
    }
    
    
    public void initGraphics() 
    {      
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        
        start = toolkit.getImage("src/images/startscreen1.jpg");
        back = toolkit.getImage("src/images/Brawl7.jpg");
        storm = toolkit.getImage("src/images/storm20.png");
        end = toolkit.getImage("src/images/Lose2.png");
    } 

    Clip themeMusic;
    
    public void initMusic() 
    {
        themeMusic = loadClip("src/audio/main2.wav");
        if(themeMusic != null)
        {
            themeMusic.loop(Clip.LOOP_CONTINUOUSLY);
        }
        
    } 

//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
}//--end of ArcadeDemo class--

