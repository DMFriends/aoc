package _2026.day02;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Day02
{
	static final char[] POINTER_CHARS = new char[] {'r', 'o', 'y', 'g', 'b', 'v'};
	
	static final char STARTING_POS = 'r';
	
	public static void main(String[] args)
	{
		int distance = 0;
		char lastPosition = STARTING_POS;
		ArrayList<Character> program = new ArrayList<>();
		
		try (Scanner file = new Scanner(new File("src/main/java/_2026/day02/input.txt")))
		{
			while (file.hasNextLine())
			{
				String line = file.nextLine();
				
				for (char c : line.toCharArray()) {
                    program.add(c);
                }
			}
		}
		catch (FileNotFoundException e)
		{
			e.printStackTrace();
		}
		
		for(char c : program)
		{
			int currentDistance = findCharIndex(POINTER_CHARS, c) - findCharIndex(POINTER_CHARS, lastPosition);
			
			if(c == lastPosition) distance += 6;
			else if(currentDistance < 0) distance += currentDistance + 6;
			else distance += currentDistance;
			lastPosition = c;
		}
		
		System.out.println(distance);
	}
	
	public static int findCharIndex(char[] arr, char target) {
	    for (int i = 0; i < arr.length; i++) {
	        if (arr[i] == target) {
	            return i;
	        }
	    }
	    return -1;
	}
}
