package _2026.day04;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Day04
{
	static final char DAMAGED = '?';
	
	public static void main(String[] args)
	{
		int total = 0;
		ArrayList<String> instructions = new ArrayList<>();
		
		try (Scanner file = new Scanner(new File("src/main/java/_2026/day04/input.txt")))
		{
			while (file.hasNextLine())
			{
				String line = file.nextLine();
				
				instructions.add(line);
			}
		}
		catch (FileNotFoundException e)
		{
			e.printStackTrace();
		}
		
		for(int i = 0; i < instructions.size(); i++)
		{
			for(int p = 1; p <= instructions.get(i).length(); p++)
			{
				char[] slots = slotsArr(p);
				boolean failed = false;
				
				for(int j = 0; j < instructions.get(i).length(); j++)
				{
					if(instructions.get(i).charAt(j) == DAMAGED) continue;
					if(slots[j % p] == DAMAGED)
					{
						slots[j % p] = instructions.get(i).charAt(j);
					}
					else if(slots[j % p] != instructions.get(i).charAt(j))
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
