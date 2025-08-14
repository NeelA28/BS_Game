/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package code;

/**
 *
 * @author 26atsr28
 */
public class Aim 
{
    private int x;
    private int y;
    private double angle;
    
    public Aim(double t)
    {
        x = 50;
        y = 0;
        angle = t;
    }
    
    public int getX() {return x;}
    public int getY() {return y;}
    
    public void countercw()
    {
        angle += Math.PI/36;
    }
    public void cw()
    {
        angle -= Math.PI/36;
    }
    public int getSin()
    {
        if(50*Math.sin(angle)>=0)
        {
            if(50*Math.sin(angle) - (int)(Math.sin(angle)*50) > .5)
                return (int)(Math.sin(angle)*50) + 1;
            else
                return (int)(Math.sin(angle)*50);
        }
        else
        {
            if(50*Math.sin(angle) - (int)(Math.sin(angle)*50) < -.5)
                return (int)(Math.sin(angle)*50) - 1;
            else
                return (int)(Math.sin(angle)*50);
        }
    }
    public int getCos()
    {
        if(50*Math.cos(angle)>=0)
        {
            if(50*Math.cos(angle) - (int)(Math.cos(angle)*50) > .5)
                return (int)(Math.cos(angle)*50) + 1;
            else
                return (int)(Math.cos(angle)*50);
        }
        else
        {
            if(50*Math.cos(angle) - (int)(Math.cos(angle)*50) < -.5)
                return (int)(Math.cos(angle)*50) - 1;
            else
                return (int)(Math.cos(angle)*50);
        }
    }
}
