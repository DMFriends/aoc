package _2026.day02;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Day02Part2
{
	static final char[] POINTER_CHARS = new char[] {'r', 'o', 'y', 'g', 'b', 'v'};
	static final char STARTING_POS = 'r';
	
	public static void main(String[] args)
	{
		int distance = 0;
		char lastPosition = STARTING_POS;
		Map<Character, Integer> charCounts = new HashMap<>();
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
		
		for(int i = 0; i < program.size(); i++)
		{
			if(charCounts.containsKey(program.get(i)))
			{
				charCounts.put(program.get(i), charCounts.get(program.get(i)) + 1);
			}
			else
			{
				charCounts.put(program.get(i), 1);
			}
		}
				
		for(char c : program)
		{
			char bestColor = c;
			int bestDist = 0;
			
			for(char p : POINTER_CHARS)
			{
				if(charCounts.containsKey(p) && charCounts.get(p) > 0)
				{
					if(calcDistance(lastPosition, p) > bestDist)
					{
						bestColor = p;
						bestDist = calcDistance(lastPosition, p);
					}					
				}
			}
			
			distance += bestDist;
			lastPosition = bestColor;
			charCounts.put(bestColor, charCounts.get(bestColor) - 1);
		}
		
		System.out.println(distance);
	}
	
	public static int calcDistance(char from, char to)
	{
		int total = 0;
		int currentDistance = findCharIndex(POINTER_CHARS, to) - findCharIndex(POINTER_CHARS, from);
		if(from == to) total += 6;
		else if(currentDistance < 0) total += currentDistance + 6;
		else total += currentDistance;
		
		return total;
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
