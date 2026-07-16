package io;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class TestBufferedWriter {
	
	public static void main(String[] args) throws Exception  {
		
		BufferedWriter file = new BufferedWriter(new FileWriter("/Users/messi/Documents/temp.txt"));
		
		file.write("dang yo da best");
		file.newLine();
		file.write("tung tung sahur");
		file.newLine();
		file.write("oooooolaaalaaaaaa");
		file.newLine();
		
		System.out.println("successfully written in the file ");
		
		file.close();
	
	}

}
