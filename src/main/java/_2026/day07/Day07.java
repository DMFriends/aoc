package _2026.day07;

import java.io.*;
import java.util.*;

public class Day07
{
	static Map<String, String> instructions = new HashMap<>();
	
	public static void main(String[] args)
	{
		try (Scanner file = new Scanner(new File("src/main/java/_2026/day07/input.txt")))
		{
			while (file.hasNextLine())
			{
				String[] line = file.nextLine().split(" ", 2);
				instructions.put(line[0], line[1]);
			}
		}
		catch (FileNotFoundException e)
		{
			e.printStackTrace();
		}
		
		int[] shovel = findCoords("SHOVEL");
		System.out.println(shovel[0] + "," + shovel[1]);
	}
	
	public static int[] findCoords(String loc)
	{
		int[] res = new int[2];
		
		String rule = instructions.get(loc);
		String[] ruleSplit = rule.split(" ");
		
		if(rule.contains("is at"))
		{
			String[] coords = ruleSplit[2].split(",");
			res[0] = Integer.parseInt(coords[0]);
			res[1] = Integer.parseInt(coords[1]);
		}
		else if(rule.contains("is between"))
		{
			int[] coord1 = findCoords(ruleSplit[2]);
			int[] coord2 = findCoords(ruleSplit[4]);
			
			res[0] = (coord1[0] + coord2[0]) / 2;
			res[1] = (coord1[1] + coord2[1]) / 2;
		}
		else if(rule.contains("from"))
		{
			String[] shifts = ruleSplit[1].split(",");
			int shiftX = Integer.parseInt(shifts[0]);
			int shiftY = Integer.parseInt(shifts[1]);
			
			int[] coords = findCoords(ruleSplit[3]);
			
			res[0] = coords[0] + shiftX;
			res[1] = coords[1] + shiftY;
		}
		
		return res;
	}
}
