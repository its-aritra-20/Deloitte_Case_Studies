package student_grade_card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;

public class StudentRegistry {
	private ArrayList<Student> sr=new ArrayList<Student>();
	public void addStudent(String name,String grade) {
		Student s=new Student(name,grade);
		sr.add(s);
	}
	public void sortByGrade() {
		Collections.sort(sr,new CompByGrade());
		displayAll();
	}
	public void displayAll() {
		for(Student e:sr) {
			System.out.println(e.toString());
		}
	}
	public void searchByName(String name) {
		for(Student e:sr) {
			if(name.equals(e.getName())) {
				System.out.println("Name "+name+" got Grade: "+e.getGrade());
				return;
			}
		}
		System.out.println("Invalid Name!!");
	}
	public void removeDuplicates() {
		System.out.println("Duplicates removed!!");
		LinkedHashSet<Student> l=new LinkedHashSet<Student>(sr);
		for(Student e:l) {
			System.out.println(e.toString());
		}
	}
}
