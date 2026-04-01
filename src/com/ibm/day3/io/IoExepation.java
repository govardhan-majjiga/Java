package com.ibm.day3.io;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.nio.file.Path;
import java.util.List;

public class IoExepation {
	
	public static void main(String[] args) {
		System.out.println("Start");
		List<String> lines =null;
		try {
			lines =Files.readAllLines(Path.of("data.txt"));
		}
		catch (IOException e) {
			e.printStackTrace();
		}
		if(lines != null) {
			for(String line : lines)
				System.out.println(line);
		}
		
		System.out.println("End");
	}
}
