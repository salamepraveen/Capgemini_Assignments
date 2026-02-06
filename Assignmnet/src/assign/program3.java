package assign;

import java.util.Scanner;

class user{
	
	String name;
	int rollNo;
	String s1,s2,s3;
	
	int m1,m2,m3;
	void login(String name,int rollNo) {
		this.name=name;
		this.rollNo=rollNo;
		System.out.println("Login success");
	}
	
	void logout() {
		System.out.println("user logged out");
	}
	
	void updateProfile(String name,int rollNo) {
		this.name=name;
		this.rollNo=rollNo;
		System.out.println("Profile updated successfully");
	}
	
}

class student extends user{
	
	
	
	
	void registercourse(String s1,String s2, String s3) {
		this.s1=s1;
		this.s2=s2;
		this.s3=s3;
		System.out.println("Course registered successfully");
	}
	
	
	
	   void displayDetails() {
	        System.out.println("Student Name: " + name);
	        System.out.println("Roll No: " + rollNo);
	        System.out.println("Marks:");
	        System.out.println("Subject 1: " + m1 + s1);
	        System.out.println("Subject 2: " + m2 + s2);
	        System.out.println("Subject 3: " + m3 + s3);
	    }
}

class Teaching extends user {
	void uploadmarks(int m1,int m2,int m3) {
		this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
	}
}

class NonTeachingStaff extends user {
    void approveLeave() {
        System.out.println("Leave approved successfully");
    }
}
public class program3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        student s = new student();
        Teaching t=new Teaching();

       
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        s.login(name, roll);

        s.registercourse("Maths","Chem","Phy");
        
        System.out.print("Enter marks for Subject 1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter marks for Subject 2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter marks for Subject 3: ");
        int m3 = sc.nextInt();

        t.uploadmarks(m1, m2, m3);

      
        s.displayDetails();
	}

}
