
package com.arraylist.bugtracking;

import java.util.Scanner;

public class BugTrackingApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BugService service = new BugService();

        int choice;

        do {

            System.out.println("\n1. Add Bug");
            System.out.println("2. View Bugs");
            System.out.println("3. Remove Bug");
            System.out.println("4. Update Bug Priority");
            System.out.println("5. Exit");

            System.out.println("Enter your choice");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1 -> {

                    System.out.println("Enter Bug Id");
                    int id = sc.nextInt();
                    sc.nextLine();
                    
                    if(!service.isBugExists(id)) {

                        System.out.println("Enter Bug Name");
                        String name = sc.nextLine();

                        System.out.println("Enter Bug Priority");
                        String priority = sc.nextLine();

                        Bug bug = new Bug(id, name, priority);

                        service.addBug(bug);
                    }
                    else {
                        System.out.println("Bug already exists");
                    }
                }

                case 2 -> {
                    service.displayAllBugs();
                }

                case 3 -> {

                    System.out.println("Enter Bug Id to remove");
                    int id = sc.nextInt();

                    if(service.isBugExists(id)) {
                        service.removeBug(id);
                    }
                    else {
                        System.out.println("Bug Id does not exist");
                    }
                }

                case 4 -> {

                    System.out.println("Enter Bug Id");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if(service.isBugExists(id)) {

                        System.out.println("Enter new priority");
                        String priority = sc.nextLine();

                        service.updateBugPriority(id, priority);
                    }
                    else {
                        System.out.println("Bug Id does not exist");
                    }
                }

                case 5 -> {
                    System.out.println(
                        "Thank you for using Bug Tracking Application!");
                }

                default -> {
                    System.out.println("Invalid choice! Try again");
                }
            }

        } while(choice != 5);

        sc.close();
    }
}
