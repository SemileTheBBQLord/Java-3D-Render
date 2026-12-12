package New3DRender;

import javax.swing.*;
import javax.swing.JFrame;

import java.awt.Canvas;
import java.awt.Graphics;
import java.awt.Dimension;
import java.awt.BorderLayout;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;
import java.awt.image.BufferStrategy;

public class Display extends Canvas{
	static StartScreen start = new StartScreen();
	static JFrame screenFrame = new JFrame();
	private Graphics graphsForCanvas;
	private Graphs3D mapFor3dRender;
	private BufferedImage  displayImage;
	private BufferStrategy bufferStrat;
	private byte[] displayImageBytes;
	
	public Graphs3D GetFrameBuffer() { return mapFor3dRender; }
	
	public Display() {}
	
	public Display(int width, int height, String title) {
		Dimension size = new Dimension(width, height);
		setPreferredSize(size);
		setMinimumSize(size);
		setMaximumSize(size);
		
		screenFrame = new JFrame();
		screenFrame.add(this);
		screenFrame.pack();
		screenFrame.setResizable(false);
		screenFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		screenFrame.setLocationRelativeTo(null);
		screenFrame.setTitle(title);
		
		mapFor3dRender = new Graphs3D(width, height);
		displayImage = new BufferedImage(width, height, BufferedImage.TYPE_3BYTE_BGR);
		displayImageBytes = ((DataBufferByte)displayImage.getRaster().getDataBuffer()).getData();

		mapFor3dRender.Clear((byte)0x80);
		
		addMenu(screenFrame);		

		screenFrame.setVisible(true);
		
		createBufferStrategy(1);
		bufferStrat = getBufferStrategy();
		graphsForCanvas = bufferStrat.getDrawGraphics();

	}
	private void addMenu(JFrame screen) {
		JMenuBar listOfCanvasCommands =  new JMenuBar();
		JMenu menu = new JMenu("Create Objects and Reset");
		JMenuItem resetButton = new JMenuItem("Reset");
		resetButton.addActionListener(e -> {	
			start.clearCanvas();
		});
		
		JMenuItem createPlane = new JMenuItem("New Plane");
		createPlane.addActionListener(e -> {	
			start.createPlane();
		});
		
		JMenuItem createCube = new JMenuItem("New Cube");
		createCube.addActionListener(e -> {			
			start.createCube();
		});

		JMenuItem createCylinder = new JMenuItem("New Cylinder");
		createCylinder.addActionListener(e -> {			
			start.createCylinder();
		});

		JMenuItem createPyramid = new JMenuItem("New Pyramid");
		createPyramid.addActionListener(e -> {
			start.createPyramid();
		});
		
		listOfCanvasCommands.add(menu);
		menu.add(resetButton);
		menu.add(createPlane);
		menu.add(createCube);
		menu.add(createCylinder);
		menu.add(createPyramid);
		
		screen.add(listOfCanvasCommands, BorderLayout.NORTH);
	}
	public void updateScreen() {
		mapFor3dRender.copyToByteArray(displayImageBytes);
		graphsForCanvas.drawImage(displayImage, 0, 0, 
				mapFor3dRender.GetWidth(), mapFor3dRender.GetHeight(), null);
		bufferStrat.show();
	}
}
