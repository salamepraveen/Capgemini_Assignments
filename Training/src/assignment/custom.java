package assignment;
import java.util.*;
//You are developing a small Java program that allows users to enter item details and search for 
//items by their ID. However, the program currently crashes whenever the user enters invalid data—such 
//as negative values, empty strings, or non‑numeric IDs—or when the user tries to search for an 
//item that does not exist. To make the program more reliable, you must create two custom exceptions: 
//	InvalidInputException for handling incorrect or invalid user input, and DataNotFoundException for 
//	handling cases where the requested item cannot be found. The program should catch these exceptions 
//	and display simple, user‑friendly error messages so that the application continues running smoothly.

class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}

class DataNotFoundException extends Exception {
    public DataNotFoundException(String message) {
        super(message);
    }
}


public class custom {
	 static HashMap<Integer, String> items = new HashMap<>();
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		 try {
	            
	            System.out.print("Enter Item ID: ");
	            int id = sc.nextInt();
	            sc.nextLine(); 

	            if (id <= 0) {
	                throw new InvalidInputException("Item ID must be positive.");
	            }

	            System.out.print("Enter Item Name: ");
	            String name = sc.nextLine();

	            if (name.isEmpty()) {
	                throw new InvalidInputException("Item name cannot be empty.");
	            }

	            items.put(id, name);
	            System.out.println("Item added successfully.");

	          
	            System.out.print("Enter Item ID to search: ");
	            int searchId = sc.nextInt();

	            if (!items.containsKey(searchId)) {
	                throw new DataNotFoundException("Item not found with ID: " + searchId);
	            }

	            System.out.println("Item Found: " + items.get(searchId));

	        }
	        catch (InvalidInputException e) {
	            System.out.println("Input Error: " + e.getMessage());
	        }
	        catch (DataNotFoundException e) {
	            System.out.println("Search Error: " + e.getMessage());
	        }
	        catch (Exception e) {
	            System.out.println("Please enter valid numeric input.");
	        }

	        System.out.println("\nProgram continues running safely 🙂");
	        sc.close();
	    }
	}