package _2026.day03;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Day03
{
	static final char TREE = '#';
	static final char GROUND = '.';
	
	public static void main(String[] args)
	{
		int count = 0;
		ArrayList<String> gridLines = new ArrayList<>();
		
		try (Scanner file = new Scanner(new File("src/main/java/_2026/day03/input.txt")))
		{
			while (file.hasNextLine())
			{
				String line = file.nextLine();
				
				gridLines.add(line);
			}
		}
		catch (FileNotFoundException e)
		{
			e.printStackTrace();
		}
		
		boolean[][] grid = new boolean[gridLines.size()][gridLines.get(0).length()];
		
		for(int i = 0; i < grid.length; i++)
		{
			for(int j = 0; j < grid[i].length; j++)
			{
				if(gridLines.get(i).charAt(j) == TREE)
				{
					grid[i][j] = true;
				}
			}
		}
		
		for(int i = 0; i < grid.length; i++)
		{
			for(int j = 0; j < grid[i].length; j++)
			{
				for(int k = 1; i + k < grid.length && j + k < grid[i].length; k++)
				{
					if(grid[i][j] && grid[i + k][j] && grid[i][j + k] && grid[i + k][j + k])
					{
						count++;
					}
				}
			}
		}
		
		System.out.println(count);
	}
}
