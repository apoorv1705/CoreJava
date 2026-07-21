package io;


import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class ReadFromKeyboard {
	
	public static void main(String[] args)  throws Exception {
		
		PrintWriter out = new PrintWriter (new FileWriter("/Users/messi/Documents/temp.txt"));
		
		System.out.println("start writing your text here");
		
		InputStreamReader inp = new InputStreamReader(System.in);
		
		BufferedReader in = new BufferedReader (inp);
		
		String line = in.readLine();
		
		while (!line.equals("exit")) {
			out.println(line);//write next line 
			line =in.readLine();//read next line 
			
			}
		in.close();
		out.close();
		inp.close();
		}

}
