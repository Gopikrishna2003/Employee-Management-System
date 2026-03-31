package com.ems;

import java.util.*;

public class Main {
	
	public static void main(String[] args) {
		
	
		
		Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAOImpl();

        System.out.println("Program started...");

        while (true) {
            System.out.println("\n1. Add Employee");
            System.out.println("2. View All");
            System.out.println("3. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Salary: ");
                    double salary = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Department: ");
                    String dept = sc.nextLine();

                    dao.addEmployee(new Employee(name, salary, dept));
                    break;

                case 2:
                    dao.getAllEmployees().forEach(e ->
                        System.out.println(e.getId() + " " + e.getName())
                    );
                    break;

                case 3:
                    System.exit(0);
            }
        }
  }
}


