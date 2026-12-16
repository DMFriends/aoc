package _2026.day08;

import java.io.*;
import java.util.*;

public class Day08Part2
{
	static ArrayList<String> data = new ArrayList<String>();
	static StringBuilder extended = new StringBuilder();
	static long passwordStart = 0;
	static long passwordLength = 0;
	
	public static void main(String[] args)
	{
		try (Scanner file = new Scanner(new File("src/main/java/_2026/day08/input.txt")))
		{
			while (file.hasNextLine())
			{
				data.add(file.nextLine());
			}
		}
		catch (FileNotFoundException e)
		{
			e.printStackTrace();
		}
		
		extended.append(data.get(0).split(" ")[1]);
		passwordStart = Long.parseLong(data.get(1).split(" ")[2]) + 100000000000000L;
		passwordLength = Integer.parseInt(data.get(2).split(" ")[2]);
		
		StringBuilder password = new StringBuilder();
		
		for(long i = passwordStart; i <= passwordStart - 1 + passwordLength; i++)
		{
			password.append(letterAt(i));
		}
		
		System.out.println(password.toString());
	}
	
	public static char letterAt(long pos)
	{
		while(pos > extended.toString().length())
		{
			long n = extended.toString().length();
			int step = 0;
			while(n < pos)
			{
				step++;
				n += step;
			}
			
			long chunk = n - step + 1;
			long offset = pos - chunk;
			pos = 2*step - 1 - offset;
			
		}
		
		return extended.toString().charAt((int) pos - 1);
	}
}
