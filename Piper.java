/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package code;

import java.awt.Toolkit;
import java.awt.Image;
import java.util.ArrayList;

/**
 *
 * @author 26atsr28
 */
public class Piper extends Brawler
{
    private Image img;
    
    
    public Piper(int h)
    {
        super(3,1000, 15 , 10, 600,h);
        initGraphics();
    }
    
    public Image getImage() { return img; }
    
    public ArrayList<Projectile> shoot(ArrayList<Projectile> bullets, int sx, int sy, int p)
    {
        Projectile z= new Projectile(p);
        z.fireWeapon(getX() + getpw()/2, getY() +getph()/2,sx + 5, sy + 5);
        bullets.add(z);
        return bullets;
    }
    
    public void initGraphics() 
    {      
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        
        img = toolkit.getImage("src/images/colta11.png");
    } 
}
