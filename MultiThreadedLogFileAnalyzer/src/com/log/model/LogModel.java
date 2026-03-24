package com.log.model;

public class LogModel 
{
	private int infoCount = 0;
    private int errorCount = 0;
    private int warningCount = 0;
    public synchronized void incrementInfo() 
    {
        infoCount++;
    }
    public synchronized void incrementError() 
    {
        errorCount++;
    }
    public synchronized void incrementWarning() 
    {
        warningCount++;
    }
    public void display() 
    {
        System.out.println("INFO Count: " + infoCount);
        System.out.println("ERROR Count: " + errorCount);
        System.out.println("WARNING Count: " + warningCount);
    }
}
