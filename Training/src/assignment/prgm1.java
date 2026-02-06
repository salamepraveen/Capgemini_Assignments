package assignment;

public class prgm1 {
	public static boolean validateUsername(String username) {
	    return username.matches("[a-zA-Z]{5,12}");
	}
	
	public static boolean comparePassword(String stored, String entered) {
	    return stored.equals(entered);
	}
	
	public static void parseOrder(String order) {
	    String[] parts = order.split("\\|");

	    String orderId = parts[0].split("-")[1];
	    String product = parts[1].split("-")[1];
	    String price = parts[2].split("-")[1];

	    System.out.println("Order ID = " + orderId);
	    System.out.println("Product = " + product);
	    System.out.println("Price = " + price);
	}
	
	public static String renameFile(String fileName, String timestamp) {
	    return timestamp + "_" + fileName;
	}

	public static String reverseLastFour(String input) {
	    String first = input.substring(0, input.length() - 4);
	    String last = input.substring(input.length() - 4);

	    String reversed = new StringBuilder(last).reverse().toString();
	    return first + reversed;
	}
	
	public static void charFrequency(String text) {
	    int[] freq = new int[256];

	    for (char c : text.toCharArray()) {
	        freq[c]++;
	    }

	    for (char c : text.toCharArray()) {
	        if (freq[c] != 0) {
	            System.out.println(c + " = " + freq[c]);
	            freq[c] = 0;
	        }
	    }
	}
	
	
	public static boolean isPalindrome(String input) {
	    String rev = new StringBuilder(input).reverse().toString();
	    return input.equals(rev);
	}
	
	
	public static String updateStatus(int times) {
	    StringBuilder sb = new StringBuilder("Status");

	    for (int i = 0; i < times; i++) {
	        sb.append(" updated");
	    }

	    return sb.toString();
	}

	
	public static String trimName(String name) {
	    return name.trim();
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(validateUsername("Hrlllo123"));

	    System.out.println(comparePassword("Admin@123", "admin@123"));

	    System.out.println(renameFile("resume.pdf", "20260129"));

	    System.out.println(reverseLastFour("1234567890"));

	    charFrequency("hello");

	    System.out.println(isPalindrome("madam"));

	    System.out.println(updateStatus(5));
	}

}
