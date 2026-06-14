package com.selfpractic;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class IndexmismatchExceptions {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("Main Method Started");
		File f = new File("C:\\Users\\kodan\\OneDrive\\Desktop\\Myjava Exp\\Student_1.txt");
		try {
			FileReader fr = new FileReader(f);
			try {
				int i = fr.read();
				while (i != -1) {
					System.out.print((char) i);
					i = fr.read();
					Thread.sleep(300);
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}

}
