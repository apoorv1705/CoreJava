package io;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class TestBufferedInputAndOutput {
	public static void main(String[] args) throws IOException{
		
		String source = ("/Users/messi/Downloads/wallpaperflare-cropped.jpg");
		
		String target = ("/Users/messi/Documents/temp1.txt");
		
		BufferedInputStream in = new BufferedInputStream(new FileInputStream(source));
		
		BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(target));
		
		int count =in.read();
		
		System.out.println(count);
		
		while (count !=-1) {
			
			out.write(count );
			count = in.read();			
		}
		System.out.println("successfully");
		
		in.close();
		out.close();
		
	}

}
