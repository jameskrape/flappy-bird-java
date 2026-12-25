package com.sidnames.flappy;

import java.awt.Image;
import java.awt.Rectangle;

public class Pipe {	
    private Image pipeImg;
	private Rectangle rect;
    
    public Pipe(Rectangle bounds, Image type)
    {
    	rect = bounds;
    	pipeImg = type;
    }
    
    public Rectangle getRectangle()
    {
    	return rect;
    }
    
    public Image getImage()
    {
    	return pipeImg;
    }
}
