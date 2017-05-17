package com.sidnames.flappy;
import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;

import javax.swing.JLabel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.Timer;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class GameWindow extends JFrame implements ActionListener, KeyListener, MouseListener
{	

// PLACING AN IMAGE INSIDE OF A RECTANGLE/SHAPE:
//	private Rectangle rectangle;
//	Image img = new Image("/image/rifat.jpg");
//	rectangle.setFill(new ImagePattern(img));
	
	public static GameWindow window;
	
    private static final File DEFAULT_PIPE = null;
	private static final File RED_PIPE = null;
	private static final File BLUE_PIPE = null;
	private static final File PURPLE_PIPE = null;
	private static final File GOLD_PIPE = null;
	private static final File ORANGE_PIPE = null;
	private static final File SMALL_PIPE = null;
	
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
			Rectangle rect1 = new Rectangle(pipes.get(pipes.size() - 1).getRectangle().x + 600, GameWindow.FRAME_HEIGHT - height - 120, PIPE_WIDTH, height);
			Rectangle rect2 = new Rectangle(pipes.get(pipes.size() - 1).getRectangle().x, 0, PIPE_WIDTH, GameWindow.FRAME_HEIGHT - height - PIPE_GAP);
			Pipe pipe1 = new Pipe(rect1, randomPipeType());
			Pipe pipe2 = new Pipe(rect2, randomPipeType());
			pipes.add(pipe1);
			pipes.add(pipe2);
		}
    }
    
	public File randomPipeType()
	{
		if (!GameWindow.isSmallPipe())
		{
			int rand = (int) (Math.random() * 9) + 1;
			if (rand < 0 && rand >= 5)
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
		g.setColor(Color.cyan);
		g.fillRect(0, 0, FRAME_WIDTH, FRAME_HEIGHT);
		g.setColor(Color.orange);
		g.fillRect(0, FRAME_HEIGHT - 120, FRAME_WIDTH, 120);
		g.setColor(Color.green);
		g.fillRect(0, FRAME_HEIGHT - 120, FRAME_WIDTH, 20);
		g.setColor(Color.red);
		g.fillRect(bird.getRect().x, bird.getRect().y, bird.getRect().width, bird.getRect().height);
		for (Pipe temp : pipes)
		{
			paintPipe(g, temp);
		}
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
    	//g.drawImage(p.getFile(), (int)p.getRectangle().getX(), (int)p.getRectangle().getY(), (int)p.getRectangle().getWidth(), (int)p.getRectangle().getHeight(), null);
		g.setColor(Color.green.darker());
		g.fillRect(p.getRectangle().x, p.getRectangle().y, p.getRectangle().width, p.getRectangle().height);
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
