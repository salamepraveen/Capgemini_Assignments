package evaluation;





public class demoprgm {
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Hello";
		StringBuilder str2=new StringBuilder(str);
		System.out.println(str2);
//		str2.append("Good Morning");
//		System.out.println(str2);
		str2.insert(0,"Good Morning ");
		System.out.println(str2);
		int idx=str2.indexOf("Good Morning");
		System.out.println(idx);
		str2.delete(idx,idx+"Good Morning".length());
		System.out.println(str2);
		System.out.println(str2.reverse());
		
		
		
		StringBuilder str3=new StringBuilder("madam");
		str3.toString();
		StringBuilder str4=str3.reverse();
		str4.toString();
		str3.toString();
		System.out.println(str3.equals(str4));
		
		
	}

}
