package pgm;
import java.util.ArrayList;
public class program1 {
	public static void swap(ArrayList<Integer>list,int idx1, int idx3) {
		int temp=list.get(idx1);
		list.set(idx1,list.get(idx3));
		list.set(idx3, temp);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list=new ArrayList<>();
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);
		list.add(5);
		
		int indx1=1, indx3=3 ;
		System.out.println(list);
		swap(list,indx1,indx3);
		System.out.println(list);
	}

}
