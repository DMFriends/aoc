package _2026.day07;

import java.io.*;
import java.util.*;

public class Day07Part2
{
	static ArrayList<String> instructions = new ArrayList<>();
	static Map<String, Integer> columnOf = new HashMap<>();
	static double[][] eqX = null;
	static double[][] eqY = null;
	
	public static void main(String[] args)
	{
		try (Scanner file = new Scanner(new File("src/main/java/_2026/day07/input.txt")))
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
		
		for(String instr : instructions)
		{
			String[] instrSplit = instr.split(" ", 2);
			
			if(!columnOf.containsKey(instrSplit[0])) columnOf.put(instrSplit[0], columnOf.size());
			
			String[] ruleSplit = instrSplit[1].split(" ");
			if(instr.contains("is between"))
			{
				if(!columnOf.containsKey(ruleSplit[2])) columnOf.put(ruleSplit[2], columnOf.size());
				if(!columnOf.containsKey(ruleSplit[4])) columnOf.put(ruleSplit[4], columnOf.size());
			}
			else if(instr.contains("from"))
			{
				if(!columnOf.containsKey(ruleSplit[3])) columnOf.put(ruleSplit[3], columnOf.size());
			}
		}
		
		eqX = new double[instructions.size()][columnOf.size() + 1];
		eqY = new double[instructions.size()][columnOf.size() + 1];
		
		for(int i = 0; i < instructions.size(); i++)
		{
			fillRow(instructions.get(i), i);
		}
		
		int xCoord = (int) Math.round(solve(eqX, columnOf.get("X")));
		int yCoord = (int) Math.round(solve(eqY, columnOf.get("X")));
		System.out.println(xCoord + "," + yCoord);
	}
	
	public static void fillRow(String line, int row)
	{
		String[] lineSplit = line.split(" ");
		
		if(line.contains("is at"))
		{
			int self  = columnOf.get(lineSplit[0]);
		    int rhs   = columnOf.size();
		    
		    String[] coords = lineSplit[3].split(",");
		    eqX[row][self] = 1;
		    eqX[row][rhs] = Integer.parseInt(coords[0]);
		    
		    eqY[row][self] = 1;
		    eqY[row][rhs] = Integer.parseInt(coords[1]);
		}
		else if(line.contains("is between"))
		{
			int self  = columnOf.get(lineSplit[0]);
		    int other1 = columnOf.get(lineSplit[3]);
		    int other2 = columnOf.get(lineSplit[5]);

		    eqX[row][self] += 2;
		    eqX[row][other1] += -1;
		    eqX[row][other2] += -1;

		    eqY[row][self] += 2;
		    eqY[row][other1] += -1;
		    eqY[row][other2] += -1;
		}
		else if(line.contains("from"))
		{
		    int self = columnOf.get(lineSplit[0]);
		    int other = columnOf.get(lineSplit[4]);
		    int rhs = columnOf.size();

		    String[] shift = lineSplit[2].split(",");

		    eqX[row][self] += 1;
		    eqX[row][other] += -1;
		    eqX[row][rhs] = Integer.parseInt(shift[0]);

		    eqY[row][self] += 1;
		    eqY[row][other] += -1;
		    eqY[row][rhs] = Integer.parseInt(shift[1]);
		}
	}
	
	public static double solve(double[][] eq, int targetCol)
	{
		int nextUnusedRow = 0;
		int foundRow = -1;
		
		for(int col = 0; col < eq[0].length - 1; col++)
		{
			foundRow = -1;
			
			for(int row = nextUnusedRow; row < eq.length; row++)
			{
				if(Math.abs(eq[row][col]) > 1e-9)
				{
					foundRow = row;
					break;
				}
			}
			
			if(foundRow == -1) continue;
			
			double[] temp = eq[foundRow];
			eq[foundRow] = eq[nextUnusedRow];
			eq[nextUnusedRow] = temp;

			double divisor = eq[nextUnusedRow][col];
			for(int c = 0; c < eq[nextUnusedRow].length; c++)
			{
				eq[nextUnusedRow][c] /= divisor;
			}

			for(int row = 0; row < eq.length; row++)
			{
				if(row != nextUnusedRow && Math.abs(eq[row][col]) > 1e-9)
				{
					double factor = eq[row][col];
					for(int c = 0; c < eq[row].length; c++)
					{
						eq[row][c] -= (factor * eq[nextUnusedRow][c]);
					}
				}
			}
			
			nextUnusedRow++;
		}
		
		for(int row = 0; row < eq.length; row++)
		{
			if(Math.abs(eq[row][targetCol] - 1) > 1e-9)
			{
				continue;
			}
			
			boolean othersAllZero = true;
			for(int col = 0; col < eq[row].length; col++)
			{
				if((col != targetCol && col != eq[row].length - 1) && Math.abs(eq[row][col]) > 1e-9)
				{
					othersAllZero = true;
				}
			}
			
			if(othersAllZero) return eq[row][eq[row].length - 1];
		}
		
		return Double.NaN;
	}
}
