package _2026.day03;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Day03Part2
{
	static final char TREE = '#';
	static final char GROUND = '.';
	static boolean[][] grid;
	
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
		
		grid = new boolean[gridLines.size()][gridLines.get(0).length()];
		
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
				for(int stepDown = 0; stepDown < grid.length; stepDown++)
				{
					for(int stepRight = 1; stepRight < grid[i].length; stepRight++)
					{
						int row = i + stepDown;
						int col = j + stepRight;
						if(inBounds(row, col) && inBounds(row + stepRight, col - stepDown) && inBounds(i + stepRight, j - stepDown))
						{
							if(grid[i][j] && grid[row][col] && grid[row + stepRight][col - stepDown] &&
									grid[i + stepRight][j - stepDown]
							)
							{
								count++;
							}
						}
					}
				}
			}
		}
		
		System.out.println(count);
	}
	
	public static boolean inBounds(int row, int col)
	{
		return (row >= 0 && col >= 0 && row < grid.length && col < grid[row].length);
	}
}
