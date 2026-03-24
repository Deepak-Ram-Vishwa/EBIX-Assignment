package com.log.app;
import java.util.*;

import com.log.service.LogService;
public class LogApp 
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter log file path: ");
		String path = sc.nextLine();
		LogService s = new LogService();
		s.analyzeLogFile(path);
	}
}
