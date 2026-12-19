package _2026.day09;

import java.io.*;
import java.util.*;

public class Day09
{
	static Map<Character, String> directions = new HashMap<>(); 
	static char[][] board = null;
	static String[][] possible = null;
	static final char OBSTRUCTION = '#';
	
	public static void main(String[] args)
	{
		directions.put('|', "UD");
		directions.put('-', "LR");
		directions.put('F', "DR");
		directions.put('7', "DL");
		directions.put('L', "UR");
		directions.put('J', "UL");
		
		ArrayList<String> lines = new ArrayList<>();
		
		try (Scanner file = new Scanner(new File("src/main/java/_2026/day09/input.txt")))
		{
			while (file.hasNextLine())
			{
				String line = file.nextLine();
				lines.add(line);				
			}
		}
		catch (FileNotFoundException e)
		{
			e.printStackTrace();
		}
		
		board = new char[lines.size()][lines.get(0).length()];
		for(int i = 0; i < lines.size(); i++)
		{
			board[i] = lines.get(i).toCharArray();
		}
		
		possible = new String[board.length][board[0].length];
		for(int i = 0; i < possible.length; i++)
		{
			for(int j = 0; j < possible[i].length; j++)
			{
				if(board[i][j] == '.') possible[i][j] = "|-F7LJ";
				else if(board[i][j] == '#') possible[i][j] = "";
				else possible[i][j] = String.valueOf(board[i][j]);
			}
		}
		
		boolean changed = true;
		
		do
		{
			changed = false;
			
			for(int row = 0; row < board.length; row++)
			{
				for(int col = 0; col < board[row].length; col++)
				{
					if(possible[row][col].length() <= 1) continue;
					StringBuilder shapes = new StringBuilder();
					for(int i = 0; i < possible[row][col].length(); i++)
					{
						boolean ok = true;
						char shape = possible[row][col].charAt(i);
						
						for(int j = 0; j < 4; j++)
						{
							char dir = "UDLR".charAt(j);
							int rowNeighbor = row + rowChange(dir);
							int colNeighbor = col + colChange(dir);
							
							if(!inBounds(rowNeighbor, colNeighbor) || board[rowNeighbor][colNeighbor] == OBSTRUCTION)
							{
								if(connects(shape, dir)) ok = false;
								
							}
							else
							{
								int count = 0;
								for(int k = 0; k < possible[rowNeighbor][colNeighbor].length(); k++)
								{
									if(connects(possible[rowNeighbor][colNeighbor].charAt(k), opposite(dir))) count++;
								}
								
								if(connects(shape, dir) && count == 0) ok = false;
								if(!connects(shape, dir) && count == possible[rowNeighbor][colNeighbor].length()) ok = false;
							}
						}
						
						if(ok) shapes.append(shape);
					}
					
					if(shapes.toString().length() < possible[row][col].length())
					{
						possible[row][col] = shapes.toString();
						changed = true;
					}
				}
			}
		}
		while(changed);
		
		long total = 0;
		
		for(int row = 0; row < board.length; row++)
		{
			for(int col = 0; col < board[row].length; col++)
			{
				if(possible[row][col].length() != 1) continue;
				total += score(possible[row][col].charAt(0)) * (1 + row + (1000*col));
			}
		}
		
		System.out.println(total);
	}
	
	public static int score(char trace)
	{
		switch (trace)
		{
		case '|':
		{
			return 2;
		}
		case '-':
		{
			return 3;
		}
		case 'F':
		{
			return 5;
		}
		case '7':
		{
			return 7;
		}
		case 'L':
		{
			return 11;
		}
		case 'J':
		{
			return 13;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + trace);
		}
	}
	
	public static boolean connects(char shape, char dir)
	{
		return directions.get(shape) != null && directions.get(shape).contains(String.valueOf(dir));
	}
	
	public static char opposite(char dir)
	{
		if(dir == 'U') return 'D';
		else if(dir == 'D') return 'U';
		else if(dir == 'L') return 'R';
		else if(dir == 'R') return 'L';
		else return '\0';
	}
	
	public static int rowChange(char dir)
	{
		if(dir == 'U') return -1;
		else if(dir == 'D') return 1;
		else if(dir == 'L') return 0;
		else if(dir == 'R') return 0;
		else return 0;
	}
	
	public static int colChange(char dir)
	{
		if(dir == 'U') return 0;
		else if(dir == 'D') return 0;
		else if(dir == 'L') return -1;
		else if(dir == 'R') return 1;
		else return 0;
	}
	
	public static boolean inBounds(int row, int col)
	{
		return (row >= 0 && col >= 0 && row < board.length && col < board[row].length);
	}
}
