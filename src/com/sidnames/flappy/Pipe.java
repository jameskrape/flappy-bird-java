package com.sidnames.flappy;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public class Pipe {	
    private BufferedImage pipeImg;
    private File pipeFile;
    private int pipeHeight;
	private Random rand;
	private Rectangle rect;
    
    public Pipe(Rectangle bounds, File type)
    {
    	rect = bounds;
    	pipeFile = type;
    }
    
    public Rectangle getRectangle()
    {
    	return rect;
    }
    
    public File getFile()
    {
    	return pipeFile;
    }
    
//	private static BufferedImage image(File img)/* multiple pipe sizes/images */
//	{
//	   	BufferedImage pipeImg = null;
//	    try 
//	    {
//	        pipeFile = "";
//            pipeImg = ImageIO.read(new File(pipeFile));
//	    } 
//	    catch (IOException e) 
//	    {
//	    }
//		return null;            
//	}
}
