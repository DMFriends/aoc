package _2026.day04;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Day04Part2
{
	static final char DAMAGED = '?';
	
	public static void main(String[] args)
	{
		int total = 0;
		
		StringBuilder instructions = new StringBuilder();
		try (Scanner file = new Scanner(new File("src/main/java/_2026/day04/input.txt")))
		{
			while (file.hasNextLine())
			{
				instructions.append(file.nextLine().replace("\r", "").replace("\n", ""));
			}
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
		
		for(int p = 1; p <= instructions.length(); p++)
		{
			char[] slots = slotsArr(p);
			boolean failed = false;
			
			for(int j = 0; j < instructions.length(); j++)
			{
				if(instructions.charAt(j) == DAMAGED) continue;
				if(slots[j % p] == DAMAGED)
				{
					slots[j % p] = instructions.charAt(j);
				}
				else if(slots[j % p] != instructions.charAt(j))
				{
					failed = true;
					break;
				}
			}
			
			if(!failed)
			{
				total += p;
				break;
			}
		}
		
		System.out.println(total);
	}
	
	public static char[] slotsArr(int size)
	{
		char[] arr = new char[size];
		
		for(int i = 0; i < size; i++)
		{
			arr[i] = DAMAGED;
		}
		
		return arr;
	}
}
