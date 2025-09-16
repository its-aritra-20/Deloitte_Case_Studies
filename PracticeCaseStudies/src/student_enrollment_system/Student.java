package student_enrollment_system;

import java.util.ArrayList;
import java.util.Iterator;

public class Student {
	private String enrollmentNo;
	private String name;
	private ArrayList<Course> c=new ArrayList<Course>();
	
	public Student(String enrollmentNo, String name) {
		super();
		this.enrollmentNo = enrollmentNo;
		this.name = name;
	}
	public void addCourses(Course course) {
		c.add(course);
	}
	public String getEnrollmentNo() {
		return enrollmentNo;
	}
	public void setEnrollmentNo(String enrollmentNo) {
		this.enrollmentNo = enrollmentNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public boolean equals(Object obj) {
		if(this==obj) {
			return true;
		}
		if(obj==null|| getClass()!= obj.getClass()) {
			return false;
		}
		Student s=(Student)obj;
		return enrollmentNo.equals(s.enrollmentNo);
	}
	public int hashCode() {
		return enrollmentNo.hashCode();
	}
	@Override
	public String toString() {
		return "Student [enrollmentNo=" + enrollmentNo + ", name=" + name + "]";
		
	}
	public void display() {
		toString();
		Iterator<Course> course=c.iterator();
		while(course.hasNext()) {
			System.out.println(course.next().getCourseName());
		}
		
	}
	
	
}
