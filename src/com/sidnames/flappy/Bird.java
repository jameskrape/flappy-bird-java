package com.sidnames.flappy;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class Bird extends GameWindow
{
	private static int height;
	private static int width;
    private static Point location;
    private static double gravity = 0.5;
    private static double velocity = 0;
    private static double acceleration = 1;
    private static BufferedImage birdImg;
    private static Rectangle rect;
	    
	public Bird()
	{
		rect = new Rectangle(GameWindow.FRAME_WIDTH / 2 - 10, GameWindow.FRAME_HEIGHT / 2 - 10, 20, 20);
		//image();
		//location = new Point(width/2, height/2);
	}
	
	public Rectangle getRect()
	{
		return rect;
	}
	
	public void setRect(Rectangle futureRect)
	{
		rect = futureRect;
	}
	    
	private BufferedImage image()
	{
		return null;
//	    try {
//	      birdImg = ImageIO.read(new File("bird.png"));
//	    } catch (IOException e) {
//	    }
//		return null;
	}
	
	//need a timer to move the bird gradually cuz distance v * t
	public void move()
	{
		
		//bird goes down without pressing key
		velocity += gravity;
		location.y += velocity;
		
		//if it hits the top
		if(location.y < 0)
		{
			location.y = 0;
			velocity = 0;
		}
		
		//if it hits the bottom
		if(location.y > height)
		{
			location.y = height;
			velocity = 0;
		}
	}
	
	public Point getLocation()
	{
		return location;
	}
}