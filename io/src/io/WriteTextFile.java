package io;

import java.io.FileWriter;

public class WriteTextFile {
	public static void main(String[] args)  throws Exception{
		
		FileWriter file = new FileWriter("/Users/messi/Documents/rays.txt" , true );
		
		file.write("  what is up");
		
		System.out.println("text written succesfully ");
		
		file.close();
		
		
	}

}
