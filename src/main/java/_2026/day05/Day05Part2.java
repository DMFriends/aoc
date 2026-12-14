package _2026.day05;

import java.io.*;
import java.util.*;

public class Day05Part2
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
		
		while(!currentRound.isEmpty())
		{
			Set<Long> nextRound = new HashSet<Long>();			
			
			for(long val : currentRound)
			{
				for(String btn : buttons)
				{
					if(valuesReached.add(applyButton(val, btn))) nextRound.add(applyButton(val, btn));
				}
			}
			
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
		long res = 0;
		
		if(button.startsWith("*"))
		{
			res = value * Integer.parseInt(button.substring(1));
		}
		else if(button.startsWith("/"))
		{
			res = value / Integer.parseInt(button.substring(1));
		}
		else if(button.contains("->"))
		{
			String[] btnSplit = button.split("->");
			String valueStr = String.valueOf(value);
			res = Long.parseLong(valueStr.replace(btnSplit[0].charAt(0), btnSplit[1].charAt(0)));
		}
		else if(button.equals("oct"))
		{
			res = Long.valueOf(Long.toOctalString(value));
		}
		else if(button.equals("bksp"))
		{
			res = value / 10;
		}
		else
		{
			res = Long.parseLong(String.valueOf(value) + button);
		}
		
		return res > 9999 ? value : res;
	}
}
