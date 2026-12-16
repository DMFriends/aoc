package _2026.day08;

import java.io.*;
import java.util.*;

public class Day08
{
	static ArrayList<String> data = new ArrayList<String>();
	static StringBuilder extended = new StringBuilder();
	static int passwordStart = 0;
	static int passwordLength = 0;
	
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
		passwordStart = Integer.parseInt(data.get(1).split(" ")[2]);
		passwordLength = Integer.parseInt(data.get(2).split(" ")[2]);
		
		System.out.println(traversePassword());
	}
	
	public static String traversePassword()
	{
		int i = 1;
		
		while(extended.toString().length() < passwordStart + passwordLength - 1)
		{
			StringBuilder chunk = new StringBuilder(extended.toString().substring(i - 1, 2*i - 1)).reverse();
			extended.append(chunk);
			i++;
		}
		
		return extended.toString().substring(passwordStart - 1, passwordStart - 1 + passwordLength);
	}
}
