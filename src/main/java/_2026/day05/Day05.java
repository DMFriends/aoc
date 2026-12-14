package _2026.day05;

import java.io.*;
import java.util.*;

public class Day05
{
	static Set<Long> valuesReached = new HashSet<Long>();
	
	public static void main(String[] args)
	{
		long total = 0;
		valuesReached.add((long) 0);
		StringBuilder input = new StringBuilder();
		List<String> buttons = new ArrayList<String>();
		
		try (Scanner file = new Scanner(new File("src/main/java/_2026/day05/input.txt")))
		{
			while (file.hasNextLine())
			{
				input.append(file.nextLine());
			}
		}
		catch (FileNotFoundException e)
		{
			e.printStackTrace();
		}
		
		String[] inputSplit = input.toString().trim().split("\\s+");
		for(String s : inputSplit)
		{
			buttons.add(s.substring(1, s.length() - 1));
		}
		
		Set<Long> currentRound = new HashSet<Long>();
		currentRound.add((long) 0);
		
		for(int i = 1; i <= 3; i++)
		{
			Set<Long> nextRound = new HashSet<Long>();			
			
			for(long val : currentRound)
			{
				for(String btn : buttons)
				{
					nextRound.add(applyButton(val, btn));
				}
			}
			
			valuesReached.addAll(nextRound);
			currentRound = nextRound;
		}
		
		for(long val : valuesReached)
		{
			total += val;
		}
		
		System.out.println(total);
	}
	
	public static long applyButton(long value, String button)
	{
		if(button.startsWith("*"))
		{
			return value * Integer.parseInt(button.substring(1));
		}
		else if(button.startsWith("/"))
		{
			return value / Integer.parseInt(button.substring(1));
		}
		else if(button.contains("->"))
		{
			String[] btnSplit = button.split("->");
			String valueStr = String.valueOf(value);
			return Long.parseLong(valueStr.replace(btnSplit[0].charAt(0), btnSplit[1].charAt(0)));
		}
		else if(button.equals("oct"))
		{
			return Long.valueOf(Long.toOctalString(value));
		}
		else if(button.equals("bksp"))
		{
			return value / 10;
		}
		else
		{
			return Long.parseLong(String.valueOf(value) + button);
		}
	}
}
