package pgm;
import java.util.*;
class student{
	String name;
	int roll;
	int chem;
	int phy;
	int maths;
	
	public void setMarks(int chem,int phy,int maths) {
		this.chem=chem;
		this.phy=phy;
		this.maths=maths;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	
	public void setRoll(int roll) {
		this.roll=roll;
	}
	
	String getName() {
		return name;
	}
	
	int getRoll() {
		return roll;
	}
	
	void getMarks() {
		System.out.println("chem: "+chem+"  phy: "+phy+"  maths: "+maths);
	}
}
class Rectangle{
	int length,breadth;
	int area;
	void setData(int length, int breadth) {
		this.length=length;
		this.breadth=breadth;
	}
	
	void calculateArea() {
		area=length*breadth;
	}
	
	void display() {
		System.out.println("Area of rectangle is : "+ area);
	}
}

class BankAccount{
	private int balance=0;
	
	public void deposit(int balance) {
		if(balance>0) {
			this.balance=this.balance+balance;
			System.out.println("Successfully deposited: "+balance);
		}else {
			System.out.println("enter greater amount then 0");
		}
	}
	
	public void withdraw(int amt) {
		if(amt<=this.balance) {
			System.out.println("amount withdrawn "+amt);
			this.balance -=amt;
		}else {
			System.out.println("Insufficient amount");
		}
	}
	
	public void displaybalance() {
		System.out.println("Your account balance: "+this.balance);
	}
}

class User{
	private String password;
	
	
		public void setPassword(String oldpassword,String newpassword) {
			if(password==null) {
				password=newpassword;
				System.out.println("New password set succesfully");
		}else if(oldpassword.equals(password)) {
			password=newpassword;
			System.out.println("Password updated succesfully");
		}else {
			System.out.println("Wrong old password");
		}
	
		
	}
	
}
class vehicle{
	public void start() {
		System.out.println("Vehicle started");
	}
	
}

class bike extends vehicle{
	public void kickstart() {
		System.out.println("Bike started using kickstart");
	}
}

class Person{
	String name;
	int age;
	void persondetails(String name,int age) {
		this.name=name;
		this.age=age;
	}
}

class employee extends Person{
	int empId;
	int salary;
	
	void newEmployee(int empId,int salary) {
		this.empId=empId;
		this.salary=salary;
	}
}

class Manager extends employee{
	
	String department;
	void setDepartment(String department) {
		this.department=department;
	}
	
	void getDetails() {
		System.out.println("Person name: "+name);
		System.out.println("Peerson age: "+ age);
		System.out.println("Person empId: "+ empId);
		System.out.println("emplyoee salary: "+ salary);
		System.out.println("department "+ department);
		
	}
}

class Shape{
	
	
	
	double area() {
		return 0;
	}
}
class circle extends Shape{
	double radius;
	
	circle(double radius){
		this.radius=radius;
	}
	
	@Override
	double area() {
		return Math.PI *radius*radius;
	}
}

class rectangle extends Shape{
	
	double length,width;
	
	 rectangle(double length,double width) {
		this.length=length;
		this.width=width;
	}
	 
	 @Override
	 double area() {
		 return length*width;
	 }
}

public class OOPS {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		student s1=new student();
		s1.setName("Praveen");
		s1.setRoll(005);
		s1.setMarks(70,60,80);
		
//		System.out.println(s1.getName());
//		System.out.println(s1.getRoll());
//		s1.getMarks();
		
//		Rectangle r1=new Rectangle();
//		r1.setData(5, 7);
//		r1.calculateArea();
//		r1.display();
		
//		BankAccount acc1=new BankAccount();
//		acc1.deposit(5000);
//		acc1.withdraw(3000);
//		acc1.displaybalance();

//		User u1=new User();
//		u1.setPassword(null, "abcd123");
//		u1.setPassword("abcd123","abcdefgh");
//		u1.setPassword("abcd", "abcdddd");
		
//		bike b1=new bike();
//		b1.start();
//		b1.kickstart();
//		
//		Manager m1=new Manager();
//		m1.persondetails("Praveen",21);
//		m1.newEmployee(331,20000);
//		m1.setDepartment("Technical");
//		m1.getDetails();
		
		circle c1=new circle(5.2);
		System.out.println("Area of a circle is: "+(float)c1.area());
		
		rectangle r1=new rectangle(4,5);
		System.out.println("Area of a rectangle is: "+r1.area());
		
		
	}

}
