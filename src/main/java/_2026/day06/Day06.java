package _2026.day06;

import java.io.*;
import java.util.*;
import java.util.Map.*;

public class Day06
{
	static Map<Integer, List<Integer>> lights = new HashMap<>();
	
	public static void main(String[] args)
	{
		try (Scanner file = new Scanner(new File("src/main/java/_2026/day06/input.txt")))
		{
			while (file.hasNextLine())
			{
				String[] line = file.nextLine().split("-");
				String[] connectionsStr = line[1].split(",");

				for(String c : connectionsStr)
				{
					lights.computeIfAbsent(Integer.parseInt(line[0]), k -> new ArrayList<>()).add(Integer.parseInt(c));
					lights.computeIfAbsent(Integer.parseInt(c), k -> new ArrayList<>()).add(Integer.parseInt(line[0]));
				}
			}
		}
		catch (FileNotFoundException e)
		{
			e.printStackTrace();
		}
		
		Deque<Integer> bfsMiddle = new ArrayDeque<>();
		Map<Integer, Integer> lightDists = new HashMap<>();
		
		for(Entry<Integer, List<Integer>> entry : lights.entrySet())
		{
			if(entry.getValue().size() < 4)
			{
				bfsMiddle.add(entry.getKey());
				lightDists.put(entry.getKey(), 0);
			}
		}
		
		int last = 0;
		
		while(!bfsMiddle.isEmpty())
		{
			int current = bfsMiddle.poll();
			last = current;
			
			for(int n : lights.get(current))
			{
				if(!lightDists.containsKey(n))
				{
					lightDists.put(n, lightDists.get(current) + 1);
					bfsMiddle.add(n);
				}
			}
		}
		
		System.out.println(last);
	}
}
