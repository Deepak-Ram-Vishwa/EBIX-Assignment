package com.log.thread;
import java.util.*;

import com.log.model.LogModel;
public class LogThread extends Thread 
{
	private List<String> logs;
	private LogModel model;
    public LogThread(List<String> logs, LogModel model) 
	{
    	this.logs = logs;
	    this.model = model;
    }
	@Override
	public void run() 
	{
		for(String log : logs) 
	    {
			if(log.contains("INFO")) 
	        {
	            model.incrementInfo();
	        } 
	        else if(log.contains("ERROR")) 
	        {
	            model.incrementError();
	        } 
	        else if(log.contains("WARNING")) 
	        {
	            model.incrementWarning();
	        }
	    }
    }        
}
