package assign;
import java.util.*;
import java.lang.Integer;
import java.util.Arrays;
public class program1 {
	
	public static void palindrome(String str) {
		for(int i=0;i<=str.length()/2;i++) {
			if(str.charAt(i)!=str.charAt(str.length()-i-1)) {
					System.out.println("its is not a reverse/plaindrome");
			}
		}
	}
	
	public static void reverse(String str1, String str2) {
		boolean tr=true;
		for(int i=0;i<str1.length();i++) {
			if(str1.charAt(i)!=str2.charAt(str1.length()-i-1)) {
				tr=false;
			}
		}
		if(tr) {
			System.out.println("They are reverse");
		}else {
			System.out.println("They are not reverse of eachother");
		}
	}
	
	public static void smallestConsecutive(int[] arr) {
		int n=arr.length;
		int currSum=0;
		int sum=Integer.MAX_VALUE;
		for(int i=0;i<n;i++) {
			currSum+=arr[i];
			if(currSum<sum) {
				sum=currSum;
			}
			if(currSum>0) {
				currSum=0;
			}
		}
		System.out.println(sum);
	}
	
	public static int power(int x,int n) {
		if(n==0) {
			return 1;
		}
		int pow=power(x,n/2);
		int halfpowsqr=pow*pow;
		
		if(n%2!=0) {
			return x*halfpowsqr;
		}
		
		return halfpowsqr;
	}
	public static int negativePower(int x, int n) { 
		if (n >= 0) { 
			return power(x, n); // normal case
			} else { 
				return (int)1.0 / power(x, -n); // reciprocal for negative exponent 
			} 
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
				System.out.println("Unique Character: "+c);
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
			if(count>=2 && str.indexOf(c) == i) {
				System.out.println("repeateed Character: "+c);
			}
		}
	}
	
	public static void repeatedCharCount(String str) {
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			int count=0;
			for(int j=0;j<str.length();j++) {
				if(str.charAt(j)==c) {
					count++;
				}
			}
			if(count>=2 && str.indexOf(c) == i) {
				System.out.println("repeateed Character count: "+ c + " "+ count);
			}
		}
	}
	
	
	public static void vowelAndCons(String str) {
		str=str.toLowerCase();
		int vow=0, cons=0;
		for(int i=0;i<str.length();i++) {
			char c = str.charAt(i);
			if(c>='a' && c<='z') {
				if(c=='a' || c=='e' || c =='i'|| c == 'o' || c=='u') {
					vow++;
				}else {
					cons++;
				}
			}
		}
		
		System.out.println("Number of vowels: " + vow);
		System.out.println("Number of consonants: " + cons);
	}
	
	public static void strtoint(String str) {
		int num=0;
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			num = num * 10 + (c - '0');
		}
		System.out.println(num);
	}
	
	
	public static void diffEquals(String str1, String str2) {
//		String str1 = new String("hello"); 
//		String str2 = new String("hello");
		String str3 = str1; 
		// Using == 
		System.out.println("str1 == str2: " + (str1 == str2)); 
		System.out.println("str1 == str3: " + (str1 == str3)); 
		
		// Using equals() 
		
		System.out.println("str1.equals(str2): " + str1.equals(str2)); 
		System.out.println("str1.equals(str3): " + str1.equals(str3)); 
	}
	
	
	public static void removee(String str1, String str2) {
		StringBuilder result=new StringBuilder();
		for(int i=0; i<str1.length();i++) {
			char c=str1.charAt(i);
			if(str2.indexOf(c)==-1) {
				result.append(c);
			}
		}
		System.out.println(result);
	}
	
	public static void permutation(String str) {
		char[] arr=str.toCharArray();
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				for(int k=0;k<arr.length;k++) {
					if(i!=j && j!=k && i!=k) {
						System.out.println(""+arr[i]+arr[j]+arr[k]);
					}
				}
			}
		}
	}
	
	public static void anagrams(String str1, String str2) {
		char[] s1=str1.toCharArray();
		char[] s2=str2.toCharArray();
		
		Arrays.sort(s1);
		Arrays.sort(s2);
		
		if(s1.equals(s2)) {
			System.out.println("its a Anagram of eachother");
		}else {
			System.out.println("its not a anagram");
		}
		
	
	}
	
	
	public static void stringrear(String str) {
		str=str.toLowerCase();
		char[] c=str.toCharArray();
		Arrays.sort(c);
		for(char x:c) {
			System.out.print(x);
		}
	}
	
	
	public static void arraysort(int[] arr) {
		int n=arr.length;
		
		for(int i=0;i<n-1;i++) {
			for(int j=0;j<n-i-1;j++) {
				if(arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
					
				}
			}
		}
		
		for(int x:arr) {
			System.out.print(x);
		}
	}
	
	public static void avginput(int[] arr,int n) {
		int avg=0;
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
		}
		System.out.println("Average is: "+sum/n);
	}
	
	
	public static void calculateEvenOddSum(int[] numbers) { 
		int evenSum = 0, oddSum = 0; 
		for (int num : numbers) { 
			if (num % 2 == 0) { evenSum += num; 
			} else{ oddSum += num; } 
		} System.out.println("Sum of even numbers: " + evenSum);
		System.out.println("Sum of odd numbers: " + oddSum); 
	}
	
	// Function to count occurrences of 'a' in a string
	public static int countA(String input) {
	    int count = 0;
	    for (int i = 0; i < input.length(); i++) {
	        if (input.charAt(i) == 'a') {
	            count++;
	        }
	    }
	    return count;
	}

	// Function to check leap year
	public static void isLeapYear(int year) {
	        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
	            System.out.println(year + " is a Leap Year.");
	        } else {
	            System.out.println(year + " is NOT a Leap Year.");
	        }
	    }
    
	// Function to print not-repeated digits in an array
	public static void printNotRepeatedDigits(int[] arr) {
	    for (int i = 0; i < arr.length; i++) {
	        boolean isRepeated = false;

	        // check if arr[i] appears elsewhere
	        for (int j = 0; j < arr.length; j++) {
	            if (i != j && arr[i] == arr[j]) {
	                isRepeated = true;
	                break;
	            }
	        }

	        if (!isRepeated) {
	            System.out.print(arr[i] + " ");
	        }
	    }
	}
	
	
	
	public static void printSecondLargest(int[] arr) {
	    if (arr.length < 2) {
	        System.out.println("Array must have at least two elements.");
	        return;
	    }

	    int largest = Integer.MIN_VALUE;
	    int secondLargest = Integer.MIN_VALUE;

	    for (int num : arr) {
	        if (num > largest) {
	            secondLargest = largest;
	            largest = num;
	        } else if (num > secondLargest && num != largest) {
	            secondLargest = num;
	        }
	    }

	    if (secondLargest == Integer.MIN_VALUE) {
	        System.out.println("No second largest element found.");
	    } else {
	        System.out.println("Second largest number: " + secondLargest);
	    }
	}
	
	
	
	public static void printOddEven(int[] arr) {
	    System.out.print("Even numbers: ");
	    for (int num : arr) {
	        if (num % 2 == 0) {
	            System.out.print(num + " ");
	        }
	    }

	    System.out.print("\nOdd numbers: ");
	    for (int num : arr) {
	        if (num % 2 != 0) {
	            System.out.print(num + " ");
	        }
	    }
	}
 
	
	
	// Function to print prime factors of a number
	public static void printPrimeFactors(int num) {
	    
	    while (num % 2 == 0) {
	        System.out.print(2 + " ");
	        num /= 2;
	    }

	  
	    for (int i = 3; i <= Math.sqrt(num); i += 2) {
	        while (num % i == 0) {
	            System.out.print(i + " ");
	            num /= i;
	        }
	    }

	    
	    if (num > 2) {
	        System.out.print(num + " ");
	    }
	}
	
	
	public static void printPrimesInRange(int start, int end) {
	    for (int num = start; num <= end; num++) {
	        if (isPrime(num)) {
	            System.out.print(num + " ");
	        }
	    }
	}

	//  check prime
	public static boolean isPrime(int n) {
	    if (n <= 1) return false;
	    for (int i = 2; i <= Math.sqrt(n); i++) {
	        if (n % i == 0) return false;
	    }
	    return true;
	}
	
	
	
	public static boolean isStrongNumber(int num) {
	    int original = num;
	    int sum = 0;

	    while (num > 0) {
	        int digit = num % 10;
	        sum += factorial(digit);
	        num /= 10;
	    }

	    return sum == original;
	}

	// to calculate factorial
	private static int factorial(int n) {
	    int fact = 1;
	    for (int i = 1; i <= n; i++) {
	        fact *= i;
	    }
	    return fact;
	}


	
	public static void isPerfectNumber(int num) {
	    int sum = 0;
	    for (int i = 1; i <= num / 2; i++) {
	        if (num % i == 0) {
	            sum += i;
	        }
	    }
	    if(sum==num) {
	    	System.out.println("Perfect Number");
	    }else {
	    	System.out.println("Not Perfect");
	    }
	}
	
	// Armstrong
	public static void isArmstrong(int num) {
	    int original = num;
	    int sum = 0;
	    int digits = String.valueOf(num).length();

	    while (num > 0) {
	        int digit = num % 10;
	        sum += Math.pow(digit, digits);
	        num /= 10;
	    }

	    if(sum==original) {
	    	System.out.println("Armstrong Number");
	    }else {
	    	System.out.println("Not Perfect");
	    }
	}
	
	
	public static void findMinMax(int[] arr) {
	    int min = arr[0];
	    int max = arr[0];

	    for (int num : arr) {
	        if (num < min) min = num;
	        if (num > max) max = num;
	    }

	    System.out.println("Smallest number: " + min);
	    System.out.println("Largest number: " + max);
	}
	
	
	public static void countEvenOdd(int[] arr) {
	    int evenCount = 0, oddCount = 0;

	    for (int num : arr) {
	        if (num % 2 == 0) {
	            evenCount++;
	        } else {
	            oddCount++;
	        }
	    }

	    System.out.println("Number of even elements: " + evenCount);
	    System.out.println("Number of odd elements: " + oddCount);
	}
	
	
	
	public static void findStringLength(String str) {
	    int count = 0;
	    for (char c : str.toCharArray()) {
	        count++;
	    }
	    System.out.println(count);
	}

	
	
	public static void removeSpaces(String str) {
	    String result = "";
	    for (int i = 0; i < str.length(); i++) {
	        if (str.charAt(i) != ' ') {
	            result += str.charAt(i);
	        }
	    }
	    System.out.println(result);
	}

	
	public static void removeSpaces2(String str) {
	    System.out.print(str.replace(" ", ""));
	}

	
	
	public static void capitalizeFirstLast(String str) {
	  
	    String[] words = str.split(" ");
	    String result = "";

	   
	    for (String word : words) {
	        if (word.length() == 1) {
	          
	            result += word.toUpperCase() + " ";
	        } else {
	            
	            char first = Character.toUpperCase(word.charAt(0));
	            
	            char last = Character.toUpperCase(word.charAt(word.length() - 1));
	            
	            String middle = word.substring(1, word.length() - 1);

	            
	            result += first + middle + last + " ";
	        }
	    }

	    System.out.println(result.trim());
	}

	
	public static void findGreatestPair(int[] arr) {
	    int largest = Integer.MIN_VALUE;
	    int secondLargest = Integer.MIN_VALUE;

	    for (int num : arr) {
	        if (num > largest) {
	            secondLargest = largest;
	            largest = num;
	        } else if (num > secondLargest && num != largest) {
	            secondLargest = num;
	        }
	    }

	    System.out.println("Greatest pair: " + largest + " and " + secondLargest);
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
//		String str1=sc.nextLine();
//		String str2=sc.nextLine();
//		reverse(str1,str2);
//		int [] arr= {3, -4, 2, -3, -1, 7, -5};
//		smallestConsecutive(arr);
		String str1="Programm";
		String str2="ro";
//		removee(str1,str2);
//		int[] arr= {2,8,1,5,6,4,3,7};
//		arraysort(arr);
		
		int[] arr=new int[10];
		System.out.println("Enter 10 numbers:");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		avginput(arr,arr.length);
	}

}
