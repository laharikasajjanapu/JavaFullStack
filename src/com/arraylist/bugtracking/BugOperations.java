package com.arraylist.bugtracking;

public sealed interface BugOperations permits BugService{

	public  void addBug(Bug bug);
	
	public void displayAllBugs();
	
	public void removeBug(int bugId);
	
	public void updateBugPriority(int bugId,String newPriority);
	
	public boolean isBugExists(int bugId);
	
}
