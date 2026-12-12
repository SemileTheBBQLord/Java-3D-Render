package New3DRender;

import java.util.Arrays;


public class Bitmap {
	private final int bitmapWidth;
	private final int bitmapHeight;
	
	private final byte arrayOfComponents[];
	
	public Bitmap(int width, int height) {
		bitmapWidth = width;
		bitmapHeight = height;
		arrayOfComponents = new byte[width * height * 4];
	}
	
	public void Clear(byte shade) {
		Arrays.fill(arrayOfComponents, shade);
	}
	
	
	public void DrawPixel(int x, int y, byte a, byte b, byte g, byte r) {
		int index = (x + y * bitmapWidth) * 4;
		arrayOfComponents[index] = a;
		arrayOfComponents[index + 1] = b;
		arrayOfComponents[index + 2] = g;
		arrayOfComponents[index + 3] = r;
	}
	public void copyToByteArray(byte[] dest) {
		for (int i = 0; i < bitmapWidth * bitmapHeight; i++) {
			dest[i * 3  ] = arrayOfComponents[i * 4 + 1];
			dest[i * 3+ 1] = arrayOfComponents[i * 4 + 2];
			dest[i * 3+ 2] = arrayOfComponents[i * 4 + 3];
			
		}
	}

	public int GetWidth() {return bitmapWidth;}
	
	public int GetHeight() {return bitmapHeight;}
}
