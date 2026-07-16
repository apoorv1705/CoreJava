package io;

import java.io.FileReader;
import java.io.BufferedReader;

public class TestBufferedReader {
	
	public static void main(String[] args) throws Exception {
		
		BufferedReader file = new BufferedReader (new FileReader("/Users/messi/Documents/temp.txt"));
		
		String line = file.readLine();
		
		while (line !=null) {
			System.out.println(line);
			line = file.readLine();
			
		}
		file.close();
	}

}
