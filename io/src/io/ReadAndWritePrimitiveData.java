package io;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ReadAndWritePrimitiveData {
	
	public static void main(String[] args)  throws IOException {
		
		DataOutputStream out = new DataOutputStream(new FileOutputStream("/Users/messi/Documents/temp.txt"));
		
		out.writeInt(69);
		out.writeBoolean(false);
		out.writeDouble(21);
		out.writeChar('a');
		
		out.close();
		
		System.out.println("data added succesfully");
		
		DataInputStream in = new DataInputStream(new FileInputStream("/Users/messi/Documents/temp.txt"));
		
		System.out.println(in.readInt());
		System.out.println(in.readBoolean());
		System.out.println(in.readDouble());
		System.out.println(in.readChar());
		
		in.close();
		
	}

}
