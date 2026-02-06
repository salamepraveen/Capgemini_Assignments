package assignment;
//
//You are developing a simple Student Record Management program in Java using a collection. 
//The program must store student details such as Roll Number and Name 
//using an ArrayList (for example, as key–value style pairs like Roll No → Name). 
//The system should provide options to:
//Add a new student (roll number and name) into the list
//Update an existing student’s name using the roll number
//Delete a student record using the roll number
//Display all student records currently stored
//If the user tries to update or delete a roll number that does not exist in the collection, the program should display a simple message like “Student not found” and continue running.


import java.util.*;

class Student{
	int rollno;
	String name;
	static void add() {
		System.out.println("Enter Roll no and name");
		
	}
}

public class student {

	

    public static void main(String[] args) {
    	
    	ArrayList<String> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Student Record Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Display Students");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine(); 

      
}
