package assign;



@FunctionalInterface
interface CompareNumbers {
    boolean compare(int a, int b);
}

public class program6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CompareNumbers isGreater = (a, b) -> a > b;

        System.out.println(isGreater.compare(10, 5));  
        System.out.println(isGreater.compare(3, 8));  
        System.out.println(isGreater.compare(7, 7));    
	}

}
