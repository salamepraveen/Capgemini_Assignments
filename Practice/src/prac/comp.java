package prac;
import java.util.*;

class Studentts{
	int id;
	String name;
	int marks;
	
	Studentts(int id, String name, int marks){
		this.id=id;
		this.name=name;
		this.marks=marks;
	}
	
	public String toString() {
		return id +" "+name+" "+marks;
	}
}


class SortByMarks implements Comparator<Studentts>{
	public int compare(Studentts s1,Studentts s2) {
		return s2.marks-s1.marks;
	}
}

public class comp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Studentts> list=new ArrayList<>();
		list.add(new Studentts(1,"A",80));
		list.add(new Studentts(2,"B",75));
		list.add(new Studentts(3,"C",70));
		
//		Collections.sort(list,new SortByMarks());
//		list.sort(Comparator.comparingInt(s -> s.marks));

		System.out.println(list);
		for(Studentts s:list) {
			System.out.println(s);
		}

	}
}
