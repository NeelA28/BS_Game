/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package code;

import java.awt.Dimension;
import java.awt.Toolkit;

/**
 *
 * @author 26atsr28
 */
public class Brawler
{
    private int health;
    private int x;  //The horizontal X position of the (left side of the) ball  
    private int y;  //The vertical Y position of the (top of the) ball  
    private int speed;   //The horizontal velocity of the ball.  
    private int bw;
    private int bh;
    private int range;
    private int pw;
    private int ph;  
    private int lives;
    static Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    
    public Brawler(int s, int h, int xx, int yy, int r,int l)
    {
        pw = 60;
        x = l;
        if(l != 0)
            x = l - pw;
        y = 350;
        speed = s;
        bw = xx;
        bh = yy;
        range = r;
        ph = 73;
        health = h;
        lives = 3;
    }
    
    public int getHealth() {return health;}
    public int getX() {return x;}
    public int getY() {return y;}
    public int getbw() {return bw;}
    public int getbh() {return bh;}
    public int getpw() {return pw;}
    public int getph() {return ph;}
    public int getLives() {return lives;}
    public int getRange() {return range;}
    
    public void changeHealth(int a)
    {
        health -= a;
    }
    public void changeLives() {lives--;}
    public void setX(int in) {x=in;}
    public void setY(int in) {y=in;}
    
    public void moveUp()
    {  
        y=y-speed;    //Move it up one height
        if (y<0)  
            y=0;                //Don't let it go off the frame
    }
    public void moveDown()
    { 
        y=y+speed;    //Move it down one height
        if (y>screenSize.height-ph)
            y=screenSize.height-ph;  //Don't let it go off the frame.
    }
    public void moveRight()
    {
        x=x+speed;      //Move right one width
        if (x > screenSize.width-pw) 
            x=screenSize.width-pw;    //Don't let it go off the frame.
    }
    public void moveLeft()
    {
        x=x-speed;      //Move left one width
        if (x < 0) 
            x=0;                //Don't let it go off the frame.
    }
    public boolean intersect(int px, int py, int pex, int pey)
    {
        if(getX()>px && getX()<pex && getY()>py && getY()<pey)
            return true;
        else if(getX() + pw>px && getX() + pw<pex && getY()+ph>py && getY()+ph<pey)
            return true;
        else if(getX()>px && getX()<pex && getY()+ph>py && getY()+ph<pey)
            return true;
        else if(getX() + pw>px && getX() + pw<pex && getY()>py && getY()<pey)
            return true;
        else
            return false;
    }
    public boolean intersecta(int px, int py, int pex, int pey)
    {
        if(getX()>px && getX()<pex && getY()>py && getY()<pey)
            return true;
        else if(getX() + pw>px && getX() + pw<pex && getY()>py && getY()<pey)
            return true;
        else 
            return false;
    }
    public boolean intersectr(int px, int py, int pex, int pey)
    {
        if(getX() + pw>px && getX() + pw<pex && getY()>py && getY()<pey)
            return true;
        else if(getX() + pw>px && getX() + pw<pex && getY()+ph>py && getY()+ph<pey)
            return true;
        else 
            return false;
    }
    public boolean intersectl(int px, int py, int pex, int pey)
    {
        if(getX()>px && getX()<pex && getY()>py && getY()<pey)
            return true;
        else if(getX()>px && getX()<pex && getY()+ph>py && getY()+ph<pey)
            return true;
        else 
            return false;
    }
    public boolean intersectb(int px, int py, int pex, int pey)
    {
        if(getX() + pw>px && getX() + pw<pex && getY()+ph>py && getY()+ph<pey)
            return true;
        else if(getX()>px && getX()<pex && getY()+ph>py && getY()+ph<pey)
            return true;
        else 
            return false;
    }
}
