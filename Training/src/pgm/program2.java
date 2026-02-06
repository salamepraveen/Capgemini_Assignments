package pgm;
import java.util.*;

public class program2 {
	
	public static int power(int num,int p) {
		if(num==0) {
			return 1;
		}
		if (p < 0)
	        return 1 / power(num, -p);
		
		int halfpower=power(num,p/2);
		int halfpowsqr=halfpower*halfpower;
		if(p%2!=0) {
			return num*halfpowsqr;
		}
		return halfpowsqr;
	}
	
	public static void uniqueChar(String str) {
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			int count=0;
			for(int j=0;j<str.length();j++) {
				if(str.charAt(j)==c) {
					count++;
				}
			}
			if(count==1) {
				System.out.println("unique character: "+c);
			}
		}
	}
	
	public static void repeatedChar(String str) {
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			int count=0;
			for(int j=0;j<str.length();j++) {
				if(str.charAt(j)==c) {
					count++;
				}
			}
			if(count>=2 &&str.indexOf(c)==i) {
				System.out.println("repeated charater:"+c+" "+count);
			}
		}
	}
	
	public static void printrepeatedchar(String str) {
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			int count=0;
			for(int j=0;j<str.length();j++) {
				if(str.charAt(j)==c) {
					count++;
				}
			}
			if(count>=2) {
				System.out.println("repeated characters: "+c);
			}
		}
	}
	
	public static void strtoint(String str) {
		int result=0;
		int sign=1;
		int i=0;
		
		if(str.charAt(0)=='-') {
			sign=-1;
			i=1;
		}
		
		while(i<str.length()) {
			result=result*10+(str.charAt(i)-'0');
			i++;
		}
		
		System.out.println(result*sign);
	}
	
	public static void seconlargest(int arr[]) {
		int largest=Integer.MIN_VALUE;
		int seclargest=Integer.MIN_VALUE;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>largest) {
				seclargest=largest;
				largest=arr[i];
			}else if(arr[i]>seclargest && arr[i]!=largest) {
				seclargest=arr[i];
			}
		}
		System.out.println(largest+"     "+seclargest);
	}
	
	public static void reversearray(int arr[]) {
		int first=0, last=arr.length-1;
		while(first<last) {
			int temp=arr[last];
			arr[last]=arr[first];
			arr[first]=temp;
			first++;
			last--;
		}
	}
	
	public static void pairs(int arr[]) {
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				System.out.print("("+arr[i]+","+arr[j]+")");
			}
			System.out.println();		}
	}
	
	public static void binary(int arr[],int key) {
		int start=0, end=arr.length-1;
		
		while(start<=end) {
			int mid=(start+end)/2;
			
			if(arr[mid]==key) {
				System.out.println(" key found at: "+mid);
				return;
			} else if(arr[mid]<key) {
				start=mid+1;
			}else {
				end=mid-1;
			}
			
		}
	}
	
	public static void subarrays(int arr[]) {
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				for(int k=i;k<j;k++) {
					System.out.print("("+arr[k]+")");
				}
				System.out.println();
			}
		}
	}
	
	public static void maxsubarray(int arr[]) {
		int maxsum=Integer.MIN_VALUE;
		int currsum=0;
		
		int start=0;
		int end=0;
		int tempstart=0;
		for(int i=0;i<arr.length;i++) {
			currsum+=arr[i];
			if(currsum>maxsum) {
				maxsum=currsum;
				start=tempstart;
				end=i;
			}
			if(currsum<0) {
				currsum=0;
				tempstart=i+1;
			}
			
		}
		System.out.println(maxsum);
		System.out.println("start index"+start);
		System.out.println("end index"+end);
	}
	
	public static void sortstring(String str) {
		str.toLowerCase();
		char c[] = str.toCharArray();
		Arrays.sort(c);
		System.out.println(c);
		
	}
	
	
	public static void maxsubarray2(int arr[]) {
		int currsum=0;
		int MaxSum=Integer.MIN_VALUE;
		int st=0;
		int end=0;
		
		for(int i=0;i<arr.length;i++) {
			
			for(int j=i;j<arr.length;j++) {
				currsum=0;
				for(int k=i;k<j;k++) {
					currsum+=arr[k];
				}
				if(currsum>MaxSum) {
					MaxSum=currsum;
					st=i;
					end=j;
				}
			}
		}
		
		System.out.println("Max sum: "+MaxSum+" and idex are: "+st +","+end);
	}
	
	public static void maxsubarrayopt(int arr[]) {
		int currsum=0;
		int maxsum=Integer.MIN_VALUE;
		
		for(int i=0;i<arr.length;i++) {
			currsum=0;
			for(int j=i+1;j<arr.length;j++) {
				currsum+=arr[j];
				if(currsum>maxsum) {
					maxsum=currsum;
				}
			}
		}
		System.out.println(maxsum);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
//		String str="hello world";
//		str=str.replace(" ", "");
//		System.out.println(str);
		int arr[]= {1,-2,6,-1,3};
		maxsubarray2(arr);
		
		
	}

}
