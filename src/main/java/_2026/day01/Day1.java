package _2026.day01;

import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;

public class Day1
{
	public static void main(String[] args)
	{
		Map<Integer, Integer> numCounts = new HashMap<>();
		ArrayList<Integer> nums = new ArrayList<>();
		int res = 1;

		try (Scanner file = new Scanner(new File("src/main/java/_2026/day01/input.txt")))
		{
			while (file.hasNextLine())
			{
				nums.add(Integer.parseInt(file.nextLine()));
			}
		}
		catch (FileNotFoundException e)
		{
			e.printStackTrace();
		}
		
		for(int i = 0; i < nums.size(); i++)
		{
			if(numCounts.containsKey(nums.get(i)))
			{
				numCounts.put(nums.get(i), numCounts.get(nums.get(i)) + 1);
			}
			else
			{
				numCounts.put(nums.get(i), 1);
			}
		}
				
		List<Map.Entry<Integer, Integer>> numCountsSorted = new ArrayList<>(numCounts.entrySet());
		
		//numCountsSorted.sort(Map.Entry.comparingByValue(Comparator.reverseOrder())); // part 1
		numCountsSorted.sort(Map.Entry.comparingByValue()); // part 2
		
		for(int i = 0; i < 3; i++)
		{
			res *= numCountsSorted.get(i).getKey();
		}
		
		System.out.println(res);
	}
}