package com.sidnames.flappy;
import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;

import javax.imageio.ImageIO;
import javax.swing.JLabel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.Timer;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class GameWindow extends JFrame implements ActionListener, KeyListener, MouseListener
{	

	public static GameWindow window;
	
    private static final Image DEFAULT_PIPE = loadImage("pipe-green.png");
	private static final Image RED_PIPE = loadImage("pipe-red.png");
	private static final Image BLUE_PIPE = loadImage("pipe-blue.png");
	private static final Image PURPLE_PIPE = loadImage("pipe-purple.png");
	private static final Image GOLD_PIPE = loadImage("pipe-gold.png");
	private static final Image ORANGE_PIPE = loadImage("pipe-orange.png");
	private static final Image SMALL_PIPE = loadImage("pipe-green.png");
	private static final Image BACKGROUND = loadImage("background.png");
	private static final Image GROUND = loadImage("ground.png");
	private static final Image BIRD = loadImage("bird.png");
	
    private final int PIPE_GAP = 300; // aka "space"
    private final int PIPE_WIDTH = 100;
    
	public static ArrayList<Pipe> pipes;
	
	public Renderer renderer;
	
	private static Timer gameTimer;
	public boolean gameStarted;
	public boolean gameOver;
	public static boolean smallPipe;
	public static Bird bird;
	public static final int FRAME_WIDTH = 800;
	public static final int FRAME_HEIGHT = 800;
	public static int score;
	public int ticks;
	public int yMotion;
	public Random rand;
	public static JFrame frame;


	/**
	 * Create the application.
	 */
	
	public static void main(String[] args)
	{
		frame = new JFrame();
		window = new GameWindow();
		window.run();
		
	}
	
	public void run() {
		gameTimer = new Timer(40, this);
		
		renderer = new Renderer();
		rand = new Random();
		
		frame.add(renderer);
		frame.setTitle("Flappy Bird");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
		frame.addMouseListener(this);
		frame.addKeyListener(this);
		frame.setResizable(false);
		frame.setVisible(true);
		
		bird = new Bird();
		pipes = new ArrayList<Pipe>();
		
		createPipe(true);
		createPipe(true);
		createPipe(true);
		createPipe(true);
		
		gameTimer.start();
	}
	
	public void mouseClicked(MouseEvent e)
	{
		jump();
	}
	
	@Override
	public void keyReleased(KeyEvent e)
	{
		if (e.getKeyCode() == KeyEvent.VK_SPACE)
		{
			jump();
		}
	}
	
    public void createPipe(boolean start)
    {
    	int height = 50 + rand.nextInt(300);
		if (start)
		{
			// first is bottom
			Rectangle rect1 = new Rectangle(GameWindow.FRAME_WIDTH - 300 + PIPE_WIDTH + pipes.size() * 300, GameWindow.FRAME_HEIGHT - height - 120, PIPE_WIDTH, height);
			Rectangle rect2 = new Rectangle(GameWindow.FRAME_WIDTH + PIPE_WIDTH + (pipes.size() - 1) * 300, 0, PIPE_WIDTH, GameWindow.FRAME_HEIGHT - height - PIPE_GAP);
			Pipe pipe1 = new Pipe(rect1, randomPipeType());
			Pipe pipe2 = new Pipe(rect2, randomPipeType());
			pipes.add(pipe1);
			pipes.add(pipe2);
		}
		else
		{
			int x = pipes.get(pipes.size() - 1).getRectangle().x + 600;
			Rectangle rect1 = new Rectangle(x, GameWindow.FRAME_HEIGHT - height - 120, PIPE_WIDTH, height);
			Rectangle rect2 = new Rectangle(x, 0, PIPE_WIDTH, GameWindow.FRAME_HEIGHT - height - PIPE_GAP);
			Pipe pipe1 = new Pipe(rect1, randomPipeType());
			Pipe pipe2 = new Pipe(rect2, randomPipeType());
			pipes.add(pipe1);
			pipes.add(pipe2);
		}
    }
    
	public Image randomPipeType()
	{
		if (!GameWindow.isSmallPipe())
		{
			int rand = (int) (Math.random() * 10) + 1;
			if (rand <= 5)
			{
				// regular pipe
				return DEFAULT_PIPE;
			}
			else if (rand == 6)
			{
				// red pipe
				return RED_PIPE;
			}
			else if (rand == 7)
			{
				// blue pipe
				return BLUE_PIPE;
			}
			else if (rand == 8)
			{
				// purple pipe
				return PURPLE_PIPE;
			}
			else if (rand == 9)
			{
				// gold pipe
				return GOLD_PIPE;
			}
			else if (rand == 10)
			{
				// orange pipe
				return ORANGE_PIPE;
			}
		}
		else
		{
			return SMALL_PIPE;
		}
		return null;
	}
	
	public void jump()
	{
		if (gameOver)
		{
			bird.setRect(new Rectangle(FRAME_WIDTH / 2 - 10, FRAME_HEIGHT / 2 - 10, 20, 20));
			pipes.clear();
			yMotion = 0;
			score = 0;

			createPipe(true);
			createPipe(true);
			createPipe(true);
			createPipe(true);

			gameOver = false;
		}

		if (!gameStarted)
		{
			gameStarted = true;
		}
		else if (!gameOver)
		{
			if (yMotion > 0)
			{
				yMotion = 0;
			}
			yMotion -= 10;
		}
	}
	
	private static Image loadImage(String name)
	{
		File file = new File("art", name);
		try
		{
			return ImageIO.read(file);
		}
		catch (IOException e)
		{
			throw new IllegalStateException("Cannot read " + file + ". Run the game from the repo folder.", e);
		}
	}

	public static boolean isSmallPipe()
	{
		return smallPipe;
	}
	
	public static void speedCheck()
	{
		if (score == 0)
			gameTimer.setDelay(30);
		if (score == 10)
			gameTimer.setDelay(25);
		if (score == 20)
			gameTimer.setDelay(20);
	}
	
	public void repaint(Graphics g)
	{
		g.drawImage(BACKGROUND, 0, 0, FRAME_WIDTH, FRAME_HEIGHT, null);
		for (Pipe temp : pipes)
		{
			paintPipe(g, temp);
		}
		g.drawImage(GROUND, 0, FRAME_HEIGHT - 120, FRAME_WIDTH, 120, null);
		// drawn larger than the 20x20 hitbox so it is visible
		g.drawImage(BIRD, bird.getRect().x - 12, bird.getRect().y - 7, 44, 34, null);
		g.setColor(Color.white);
		g.setFont(new Font("Segoe UI", 1, 100));
		if (!gameStarted)
			g.drawString("Click to start!", 75, FRAME_HEIGHT / 2 - 50);
		if (gameOver)
		{
			g.drawString("Game Over!", 100, FRAME_HEIGHT / 2 - 50);
			gameTimer.setDelay(30);
		}
		if (!gameOver && gameStarted)
			g.drawString(String.valueOf(score), FRAME_WIDTH / 2 - 25, 100);
	}
	
    public static void paintPipe(Graphics g, Pipe p)
    {
		Rectangle r = p.getRectangle();
		// top pipes hang from y = 0, so flip them to put the lip at the gap
		int capY = r.y == 0 ? r.height : 0;
		g.drawImage(p.getImage(), r.x, r.y, r.x + r.width, r.y + r.height, 0, capY, 100, r.height - capY, null);
    }
	
	@Override
	public void mousePressed(MouseEvent e)
	{
	}

	@Override
	public void mouseReleased(MouseEvent e)
	{
	}

	@Override
	public void mouseEntered(MouseEvent e)
	{
	}

	@Override
	public void mouseExited(MouseEvent e)
	{
	}

	@Override
	public void keyTyped(KeyEvent e)
	{

	}

	@Override
	public void keyPressed(KeyEvent e)
	{

	}

	@Override
	public void actionPerformed(ActionEvent e)
	{
		int speed = 10;

		ticks++;

		if (gameStarted)
		{
			for (int i = 0; i < pipes.size(); i++)
			{
				Rectangle boundingRect = pipes.get(i).getRectangle();
				boundingRect.x -= speed;
			}
			if (ticks % 2 == 0 && yMotion < 15)
			{
				yMotion += 2;
			}
			for (int i = 0; i < pipes.size(); i++)
			{
				Rectangle boundingRect= pipes.get(i).getRectangle();
				if (boundingRect.x + boundingRect.width < 0)
				{
					pipes.remove(i);
					if (boundingRect.y == 0)
					{
						createPipe(false);
					}
				}
			}
			bird.getRect().y += yMotion;
			for (Pipe temp : pipes)
			{
				Rectangle pipeRect = temp.getRectangle();
				if (pipeRect.y == 0 && bird.getRect().x + bird.getRect().width / 2 > pipeRect.x + pipeRect.width / 2 - 10 && bird.getRect().x + bird.getRect().width / 2 < pipeRect.x + pipeRect.width / 2 + 10)
				{
					score++;
					speedCheck();
				}
				if (pipeRect.intersects(bird.getRect()))
				{
					gameOver = true;
					if (bird.getRect().x <= pipeRect.x)
					{
						bird.getRect().x = pipeRect.x - bird.getRect().width;
					}
					else
					{
						if (pipeRect.y != 0)
						{
							bird.getRect().y = pipeRect.y - bird.getRect().height;
						}
						else if (bird.getRect().y < pipeRect.height)
						{
							bird.getRect().y = pipeRect.height;
						}
					}
				}
			}
			if (bird.getRect().y > FRAME_HEIGHT - 120 || bird.getRect().y < 0)
			{
				gameOver = true;
			}
			if (bird.getRect().y + yMotion >= FRAME_HEIGHT - 120)
			{
				bird.getRect().y = FRAME_HEIGHT - 120 - bird.getRect().height;
				gameOver = true;
			}
		}
		renderer.repaint();
	}
	
}
