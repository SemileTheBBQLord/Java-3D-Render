package New3DRender;

public class StartScreen {
	static StartScreen start = new StartScreen();
	static Display mainScreen = new Display(800,600,"3D Render");
	static Graphs3D canvas3D = mainScreen.GetFrameBuffer(); 
	static boolean screenRunning;
	
	public static void main(String[] args) {
		start.setConsoleRunning(true);
		start.UpdateAndDraw();
	}
	
	void setConsoleRunning(boolean isRunning) {
		screenRunning = isRunning;
	}
	
	public void UpdateAndDraw() {
		while(screenRunning){
			canvas3D.Clear((byte)0x00);
			mainScreen.updateScreen();
		}
		
	}

	public void clearCanvas() {
		start.setConsoleRunning(false);
		
		canvas3D.Clear((byte)0x80);	
		mainScreen.updateScreen();
	}

	public void createPlane() {
		start.setConsoleRunning(true);	
		
		canvas3D.Clear((byte)0x00);
		mainScreen.updateScreen();
		
			for(int j = 100; j < 200; j++){
				canvas3D.DrawScanBuffer(j, 400 - j, 400 + j); 
			}
		
		canvas3D.FillShape(100, 200);
		mainScreen.updateScreen();
	}
	public void createCube() {
		
		start.setConsoleRunning(true);			
		canvas3D.Clear((byte)0x00);
		mainScreen.updateScreen();
		
			for(int j = 100; j < 200; j++){
				canvas3D.DrawScanBuffer(j, 500 - j, 500 + j); 
			}
		
		canvas3D.FillShape(100, 200);
		mainScreen.updateScreen();
	} 
	public void createCylinder() {
		canvas3D.Clear((byte)0x00);
		mainScreen.updateScreen();
	}
	public void createPyramid() {
		canvas3D.Clear((byte)0x00);
		
		for(int j = 100; j < 200; j++){
			canvas3D.DrawScanBuffer(j, 300 - j, 300 + j); 
		}
	
		canvas3D.FillShape(100, 200);
		mainScreen.updateScreen();
	}
}
