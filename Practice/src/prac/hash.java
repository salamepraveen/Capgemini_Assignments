package prac;
import java.util.*;
public class hash {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Person,String> map=new HashMap<>();
		Person p1=new Person("Alice",1);
		Person p2=new Person("Bob",2);
		Person p3=new Person("Alice",1);
		map.put(p1,"Engineer");
		map.put(p2, "Designer");
		map.put(p3, "Manager");
		System.out.println(map.size());
		System.out.println("value for p1"+map.get(p1));
		System.out.println("Value for p3"+map.get(p3));
	}

}

class Person {
    String name;
    int id;

    Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person other = (Person) obj;
        return id == other.id && Objects.equals(name, other.name);
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', id=" + id + "}";
    }
}

