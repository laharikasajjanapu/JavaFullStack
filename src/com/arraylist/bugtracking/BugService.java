package com.arraylist.bugtracking;

import java.util.ArrayList;

public final class BugService implements BugOperations {

	ArrayList<Bug> bugs=new ArrayList<>();
	
	public  void addBug(Bug bug) {
		bugs.add(bug);
		System.out.println("Bug Added Successfully");
	}
	public void displayAllBugs() {
		
		if(bugs.isEmpty()) {
			System.out.println("No bugs found");
			return;
		}
		
		for(Bug b:bugs) {
			System.out.println(b);
		}
		
	}
	
	public void removeBug(int bugId) {
		
		for(Bug b:bugs) {
			if(b.getBugId()==bugId) {
				bugs.remove(b);
				System.out.println("Bug removed successfully");
				return;
			}
		}
		
	}
	
	
	public void updateBugPriority(int bugId, String newPriority) {
		
		for(Bug b:bugs) {
			if(b.getBugId()==bugId) {
				b.setPriority(newPriority);
				System.out.println("Priority updated successfully");
				System.out.println(b);
				return;
			}
		}
	}
	
	
	public boolean isBugExists(int bugId) {
		for(Bug b:bugs) {
			if(b.getBugId()==bugId) {
				return true;
			}
		}
		return false;
	}
}

