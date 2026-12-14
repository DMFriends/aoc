package _2026.day06;

import java.io.*;
import java.util.*;
import java.util.Map.*;

public class Day06Part2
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
		
		int n = (int) Math.sqrt(lights.size());

		int cornerA = -1;
		for (Entry<Integer, List<Integer>> entry : lights.entrySet())
		{
		    if (entry.getValue().size() == 2)
		    {
		        cornerA = entry.getKey();
		        break;
		    }
		}

		Map<Integer, Integer> distA = bfs(cornerA);

		int cornerB = -1;
		for (Entry<Integer, List<Integer>> entry : lights.entrySet())
		{
		    if (entry.getValue().size() == 2 && distA.get(entry.getKey()) == n - 1)
		    {
		        cornerB = entry.getKey();
		        break;
		    }
		}
		
		Map<Integer, Integer> distB = bfs(cornerB);

		Map<Integer, Integer> rows = new HashMap<>();
		Map<Integer, Integer> cols = new HashMap<>();
		for (int light : lights.keySet())
		{
		    int a = distA.get(light);
		    int b = distB.get(light);
		    int col = (a - b + n - 1) / 2;

		    cols.put(light, col);
		    rows.put(light, a - col);
		    
		    
		}
		
		System.out.println(cols.get(2026) + " - " + cols.get(1) + " + 47 = " + (cols.get(2026) - cols.get(1) + 47));
		System.out.println(rows.get(2026) + " - " + rows.get(1) + " + 30 = " + (rows.get(2026) - rows.get(1) + 30));
	}
	
	public static Map<Integer, Integer> bfs(int startingLight)
	{
		Deque<Integer> bfsMiddle = new ArrayDeque<>();
		Map<Integer, Integer> lightDists = new HashMap<>();
		
		bfsMiddle.add(startingLight);
		lightDists.put(startingLight, 0);
		
		while(!bfsMiddle.isEmpty())
		{
			int current = bfsMiddle.poll();
			
			for(int n : lights.get(current))
			{
				if(!lightDists.containsKey(n))
				{
					lightDists.put(n, lightDists.get(current) + 1);
					bfsMiddle.add(n);
				}
			}
		}
		
		return lightDists;
	}
}
