package polyy;

class vehicle{
	public void start() {
		System.out.println("vehicle starts");
	}
}

class bike extends vehicle{
	public void start() {
		System.out.println("Bike started using kickstart");
	}
}

class car extends vehicle{
	public void start() {
		System.out.println("Car statrted using self start");
	}
}



class calculator{
	
	
	
	public void add(int num1, int num2) {
		System.out.println(num1+num2);
	}
	
	public void add(int num1, int num2, int num3) {
		System.out.println(num1+num2+num3);
	}
	
}

abstract class abc{
	public void dis() {
		System.out.println("From abstract");
	}
	
	abstract void abcmethod();
		
	
}

class ab1 extends abc{
	
	void abcmethod(){
		System.out.println("Method implmented from abstract class abc");
	}
}

interface anim{
	public void dis();
}

class n implements anim{
	public void dis() {
		
	}
}

public class Main {
	
	
	public static boolean palindrome(String str) {
		
		for(int i=0;i<str.length()/2;i++) {
			if(str.charAt(i)!=str.charAt(str.length()-i-1)) {
				System.out.println("Not a palindrome");
				return false;
			}
		}
		
		return true;
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ab1 ss=new ab1();
		ss.dis();
		ss.abcmethod();
		

    }

		
	}


