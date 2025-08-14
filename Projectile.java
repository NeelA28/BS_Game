package code;


import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Toolkit;

/*
 * Code for a generic Projectile that can move across the screen
 * Spock - first written in 2006ish?
 */

public class Projectile
{
    //Constants
    //-------------------------------------------------------
    public final int HEIGHT = 3;
    public final int WIDTH = 3;

    //Instance Variables
    //-------------------------------------------------------
    private int x;  //The horizontal X position of the (left side of the) projectile 
    private int y;  //The vertical Y position of the (top of the) projectile  
    private double xVel;   //The horizontal velocity of the projectile.        
    private double yVel;   //The vertical velocity of the projectile.
    private double angle;
    private int sx;
    private int sy;
    private int player;
    private boolean frozen; //Is this projectile frozen (can't move?)
    static Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    
    //Constructor
    //-------------------------------------------------------
    public Projectile()  
    {
        frozen = true;  //Start NOT in motion (frozen).
    }
    public Projectile(int n)  
    {
        frozen = true;  //Start NOT in motion (frozen).
        player = n;
    }
    
    //Accessors
    //-------------------------------------------------------
    public int getX() {return x;}
    public int getY() {return y;}
    public int getsx() {return sx;}
    public int getsy() {return sy;}
    public boolean isFrozen() {return frozen;}
    public double getAngle() {return angle;}
    public int getPlayer() { return player; }

    
    //Modifiers
    //-------------------------------------------------------
    public void setX(int in) {x=in;}
    public void setY(int in) {x=in;}
    public void setFrozen(boolean in) {frozen=in;} 
    public void setAngle(double in) {angle=in;}
    
    public Rectangle getRect() { return new Rectangle(x,y,WIDTH,HEIGHT); }
    
    public void animate()
    {
        if (!frozen)    //Move according to the velocities.
        {
            x+=xVel;
            if (x > screenSize.width-WIDTH || x < 0) 
                frozen=true;    //If this goes off the screen, 'freeze' it.
            y+=yVel;
            if (y > screenSize.height-HEIGHT || y < 0) 
                frozen=true;    //If this goes off the screen, 'freeze' it.
        }
    }
    
    public void fireWeapon(int startX, int startY)
    {
        //Initialize this projectile based on starting location to move upwards.
        x=startX;
        y=startY;
        angle = (int)(Math.random()*361);
        xVel= 3*Math.cos(angle);
        yVel= 3*Math.sin(angle);
        frozen=false;
    }
    public void fireWeapon(int startX, int startY, int endX, int endY)
    {
        sx = startX;
        sy = startY;
        x=startX;
        y=startY;
        int xDist = endX - startX;
        int yDist = endY - startY;
        double zDist = Math.sqrt(xDist*xDist + yDist*yDist);
        double scale = zDist/12;
        xVel = xDist/scale;
        yVel = yDist/scale;
        frozen=false;
    }
    public boolean intersect(int px, int py, int pex, int pey)
    {
        if(getX()>px && getX()<pex && getY()>py && getY()<pey)
            return true;
        else
            return false;
    }
    
}  //end of Projectile class

