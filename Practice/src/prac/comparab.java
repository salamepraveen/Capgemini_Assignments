package prac;

import java.util.Objects;
import java.util.*;


public class comparab {

    public static void main(String[] args) {

        List<Student> list = new ArrayList<>();

        list.add(new Student("Charlie", 3.5));
        list.add(new Student("Bob", 3.7));
        list.add(new Student("Alice", 3.5));
        list.add(new Student("Akshit", 3.9));

        // uses natural ordering (compareTo)
        list.sort(null);

        System.out.println(list);
    }
}



class Student implements Comparable<Student> {

    private String name;
    private Double gpa;

    public Student(String name, Double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public Double getGpa() {
        return gpa;
    }

    @Override
    public int compareTo(Student other) {
        // Descending order by GPA
        return Double.compare(other.gpa, this.gpa);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return Double.compare(student.gpa, gpa) == 0 &&
               Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, gpa);
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', gpa=" + gpa + "}";
    }
}
