package com.log.service;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

import com.log.model.LogModel;
import com.log.thread.LogThread;
public class LogService 
{
	public void analyzeLogFile(String filePath)
	{
		List<String> allLogs = new ArrayList<>();
		try(BufferedReader br = new BufferedReader(new FileReader(filePath)))
		{
			String line;
			while((line = br.readLine()) != null)
			{
				allLogs.add(line);
			}
		}
		catch(IOException e)
		{
			System.out.println("Error reading file: " + e.getMessage());
			return;
		}
		LogModel model = new LogModel();
		int mid = allLogs.size() / 2;
		List<String> part1 = allLogs.subList(0, mid);
		List<String> part2 = allLogs.subList(mid, allLogs.size());
		LogThread t1 = new LogThread(part1, model);
		LogThread t2 = new LogThread(part2, model);
		t1.start();
		t2.start();
		try
		{
			t1.join();
			t2.join();
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
		model.display();
	}
}
